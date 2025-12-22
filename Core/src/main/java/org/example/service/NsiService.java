package org.example.service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.example.dto.CountryDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NsiService {

    @GrpcClient("nsi")
    private CountryServiceGrpc.CountryServiceBlockingStub countryServiceBlockingStub;

    public Page<CountryDTO> getCountries(Pageable pageable) {
        final CountriesResponse countries = countryServiceBlockingStub.getCountries(CountriesRequest.newBuilder()
                .setPageNumber(pageable.getPageNumber())
                .setPageSize(pageable.getPageSize())
                .build());
        final List<CountryDTO> dtoList = countries.getContentList().stream()
                .map(country -> CountryDTO.builder()
                        .code(country.getCode())
                        .shortName(country.getShortName())
                        .fullName(country.getFullName())
                        .build())
                .toList();
        return new PageImpl<>(dtoList, pageable, countries.getTotalElements());
    }
}
