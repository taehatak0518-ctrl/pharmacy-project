package com.my.pharmacy_back.service;

import com.my.pharmacy_back.dto.KakaoApiResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class KakaoCategorySearchService {
    private final RestClient restClient;
    // 카카오 RestApiKey 환경변수에서 가져오기
    @Value("${kakao.rest.api.key}")
    private String kakaoRestApiKey;
    // 위경도 찾기 url
    private static final String KAKAO_CATEGORY_URL = "https://dapi.kakao.com/v2/local/search/category";

    public KakaoApiResponseDto resultCategorySearch(
            double latitude, double longitude, double radius
    ){
        // PM9 = 약국, sort=distance = 가까운 순 정렬
        String url = KAKAO_CATEGORY_URL
                + "?category_group_code=PM9"
                + "&x={x}&y={y}&radius={radius}"
                + "&sort=distance";
        // map으로 매개변수 전달
        Map<String, Object> params = new HashMap<>();
        params.put("x", longitude);
        params.put("y", latitude);
        params.put("radius", radius);
        KakaoApiResponseDto response = restClient.get()
                .uri(url, params)
                .header(HttpHeaders.AUTHORIZATION, "KakaoAK " + kakaoRestApiKey)
                .retrieve()
                .body(KakaoApiResponseDto.class);   // JSON -> DTO 변환
        log.info("카테고리 검색 결과 : {}", response);
        return response;
    }

}