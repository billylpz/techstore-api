package com.billy.techstore.brand.service;

import java.util.function.Supplier;
import org.springframework.stereotype.Service;
import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.brand.entity.Brand;
import com.billy.techstore.brand.exception.BrandNotFoundException;
import com.billy.techstore.brand.repository.BrandRepository;
import com.billy.techstore.shared.mapper.BrandMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;

@Service
public class BrandServiceImpl extends CommonServiceImpl<BrandDto, Brand, BrandRepository, BrandMapper>
        implements BrandService {

    public BrandServiceImpl(BrandRepository repository, BrandMapper mapper) {
        super(repository, mapper);
    }

    @Override
    public BrandDto save(BrandDto dto) {
        throwErrorIfEntityExistsByName("Marca", dto.getName(), null);
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public BrandDto update(BrandDto dto, Long id) {
        throwErrorIfEntityExistsByName("Marca", dto.getName(), id);
        Brand brandDb = repository.findById(id).orElseThrow(() -> new BrandNotFoundException());
        brandDb.setName(dto.getName());
        return mapper.toDto(repository.save(brandDb));
    }

    // --------------HELPERS
    @Override
    protected Supplier<RuntimeException> entityNotFoundSupplier() {
        return () -> new BrandNotFoundException();
    }

}
