package com.yh.orgsync.service;

import com.yh.orgsync.domain.XOrgUser;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class UserSyncService {
    private UserSyncService() {}

    /** 활성 사용자만 필터 (Stream + 메서드 레퍼런스) */
    public static List<XOrgUser> filterActive(List<XOrgUser> src) {
        if (src == null) return List.of();
        return src.stream()
                .filter(Objects::nonNull)
                .filter(XOrgUser::isActive)
                .collect(Collectors.toList()); // Java 17이면 .toList()도 OK
    }

    /** 부서별 카운트 (groupingBy + counting, 키 순서 보존) */
    public static Map<String, Integer> countByDept(List<XOrgUser> src) {
        if (src == null) return Map.of();
        return src.stream()
                .filter(Objects::nonNull)
                // null 부서는 ""로 치환 (레거시 동작 유지)
                .collect(Collectors.groupingBy(
                        u -> Objects.toString(u.getDeptCode(), ""),
                        LinkedHashMap::new,
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                ));
    }

    /**
     * 사번 기준 중복 제거 (최초 레코드 유지).
     * toMap + mergeFunction(keep-first) + LinkedHashMap 로 입력순서 보존.
     */
    public static List<XOrgUser> distinctByEmpNo(List<XOrgUser> src) {
        if (src == null) return List.of();
        Map<String, XOrgUser> byEmpNo = src.stream()
                .filter(Objects::nonNull)
                // null 사번은 ""로 치환 (레거시 동작 유지)
                .collect(Collectors.toMap(
                        u -> Objects.toString(u.getEmpNo(), ""),
                        Function.identity(),
                        (keep, ignore) -> keep,          // 중복 시 최초 레코드 유지
                        LinkedHashMap::new               // 키 등장 순서 유지
                ));
        return List.copyOf(byEmpNo.values());
    }
}
