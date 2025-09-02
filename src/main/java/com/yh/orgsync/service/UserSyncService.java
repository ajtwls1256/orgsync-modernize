package com.yh.orgsync.service;

import com.yh.orgsync.domain.XOrgUser;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class UserSyncService {
    private UserSyncService() {}

    /** 활성 사용자만 필터 (레거시: for/if) */
    public static List<XOrgUser> filterActive(List<XOrgUser> src) {
        List<XOrgUser> out = new ArrayList<XOrgUser>();
        if (src == null) return out;

        for (int i = 0; i < src.size(); i++) {
            XOrgUser u = src.get(i);
            if (u != null && u.isActive()) {
                out.add(u);
            }
        }
        return out;
    }

    /** 부서별 카운트 (레거시: Map 누적) */
    public static Map<String, Integer> countByDept(List<XOrgUser> src) {
        Map<String, Integer> m = new LinkedHashMap<String, Integer>();
        if (src == null) return m;

        for (int i = 0; i < src.size(); i++) {
            XOrgUser u = src.get(i);
            if (u == null) continue;
            String dept = u.getDeptCode();
            if (dept == null) dept = "";
            Integer old = m.get(dept);
            if (old == null) {
                m.put(dept, 1);
            } else {
                m.put(dept, old + 1);
            }
        }
        return m;
    }

    /**
     * 사번 기준 중복 제거.
     * 최초 등장 레코드를 유지하기 위해 LinkedHashMap 사용.
     */
    public static List<XOrgUser> distinctByEmpNo(List<XOrgUser> src) {
        List<XOrgUser> out = new ArrayList<XOrgUser>();
        if (src == null) return out;

        LinkedHashMap<String, XOrgUser> seen = new LinkedHashMap<String, XOrgUser>();
        for (int i = 0; i < src.size(); i++) {
            XOrgUser u = src.get(i);
            if (u == null) continue;
            String key = u.getEmpNo();
            if (key == null) key = "";
            if (!seen.containsKey(key)) {
                seen.put(key, u);
            }
        }
        // insertion order 유지
        for (Map.Entry<String, XOrgUser> e : seen.entrySet()) {
            out.add(e.getValue());
        }
        return out;
    }
}
