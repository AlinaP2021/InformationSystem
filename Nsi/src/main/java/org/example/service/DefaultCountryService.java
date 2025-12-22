package org.example.service;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.domain.Country;

import java.util.Arrays;
import java.util.List;

@GrpcService
public class DefaultCountryService extends CountryServiceGrpc.CountryServiceImplBase {

    @Override
    public void getCountries(CountriesRequest request, StreamObserver<CountriesResponse> responseObserver) {
        final List<CountriesResponse.Country> countryList = Arrays.stream(Country.values())
                .skip(request.getPageNumber() * request.getPageSize())
                .limit(request.getPageSize())
                .map(country -> CountriesResponse.Country
                        .newBuilder()
                        .setCode(country.getCode())
                        .setShortName(country.getShortName())
                        .setFullName(country.getFullName())
                        .build())
                .toList();
        final CountriesResponse response = CountriesResponse
                .newBuilder()
                .addAllContent(countryList)
                .setTotalElements(Country.values().length)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
