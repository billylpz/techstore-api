package com.billy.techstore.order.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.billy.techstore.order.dto.OrderDto;
import com.billy.techstore.order.entity.Order;
import com.billy.techstore.order.entity.OrderItem;
import com.billy.techstore.order.exception.OrderNotFoundException;
import com.billy.techstore.order.repository.OrderRepository;
import com.billy.techstore.order.service.OrderService;
import com.billy.techstore.order.service.PdfOrderService;
import com.billy.techstore.product.entity.Product;
import com.billy.techstore.product.exception.ProductNotFoundException;
import com.billy.techstore.product.repository.ProductRepository;
import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.mapper.OrderMapper;
import com.billy.techstore.user.entity.User;
import com.billy.techstore.user.exception.UserNotFoundException;
import com.billy.techstore.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository repository;
    private final PdfOrderService pdfService;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public PageResponseDto<OrderDto> findAllPageByUserId(Pageable pageable) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (user.getId() == null) {
            throw new RuntimeException("No tienes permisos para ver esta orden.");
        }

        Page<OrderDto> page = repository.findAllPageByUserId(user.getId(), pageable)
                .map(entity -> mapper.toDto(entity));

        return new PageResponseDto<OrderDto>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Override
    @Transactional(readOnly = true)
    public OrderDto findById(Long id) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return repository.findById(id)
                .map(order -> {
                    if (user.getId() != order.getUser().getId()) {
                        throw new RuntimeException("No tienes permisos para ver esta orden.");
                    }
                    return mapper.toDto(order);
                })
                .orElseThrow(() -> new OrderNotFoundException());
    }

    @Override
    @Transactional
    public OrderDto save(OrderDto dto) {
        Order order = mapper.toEntity(dto);

        User userAuth = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (userAuth.getId() != order.getUserId()) {
            throw new RuntimeException("No tienes permisos para ejecutar esta orden.");
        }

        User user = userRepository.findById(userAuth.getId())
                .map(u -> u).orElseThrow(() -> new UserNotFoundException());
                
        order.setUser(user);
        order.setName(order.getName().trim());
        order.setLastname(order.getLastname().trim());
        order.setDocument(order.getDocument().trim());
        order.setPhoneNumber(order.getPhoneNumber().trim());
        order.setEmail(order.getEmail().trim());
        order.setShippingAddress(order.getShippingAddress().trim());
        order.setShippingDistrict(order.getShippingDistrict().trim());
        order.setShippingCity(order.getShippingCity().trim());
        order.setShippingAditionalInfo(order.getShippingAditionalInfo().trim());

        Set<Long> productIds = order.getOrderItems().stream()
                .map(item -> item.getProduct().getId())
                .collect(Collectors.toSet());

        Map<Long, Product> productsMap = productRepository.findByIdIn(new ArrayList<>(productIds))
                .stream()
                .collect(Collectors.toMap(p -> p.getId(), p -> p));

        List<OrderItem> orderItems = order.getOrderItems().stream()
                .map(item -> {
                    Product p = productsMap.get(item.getProduct().getId());

                    if (p == null) {
                        throw new ProductNotFoundException();
                    }
                    item.setProduct(p);
                    item.setPrice(p.getPrice());
                    item.setSubTotalAmount(item.getSubTotal());
                    return item;
                }).collect(Collectors.toList());

        order.getOrderItems().clear();
        orderItems.forEach(i -> order.addOrderItem(i));
        order.setTotalAmount(order.getTotal());

        return mapper.toDto(repository.save(order));
    }

    @Override
    public byte[] generateOrderPdf(Long orderId) {
        // 1. Obtienes la orden desde el service
        OrderDto order = this.findById(orderId);

        // 2. Generas el PDF (puedes crear una clase Service específica para esto)
        byte[] pdfBytes = pdfService.generateOrderPdf(order);

        return pdfBytes;
    }

}
