package com.yh.orgsync;

import com.yh.orgsync.domain.XOrgUser;
import com.yh.orgsync.parser.FileParser;
import com.yh.orgsync.service.UserSyncService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class AppTest {

    @Test
    void parseNAggregateToLegacyTest() throws Exception {
        List<XOrgUser> users = FileParser.parse("src/test/resources/users.txt");
        // 유효하지 않은 라인 2건(사번/이름 누락) 스킵 → 총 6건 파싱 기대
        assertThat(users).hasSize(6);

        List<XOrgUser> deduped = UserSyncService.distinctByEmpNo(users);
        // A1003 중복 1건 제거 → 5건
        assertThat(deduped).hasSize(5);

        List<XOrgUser> actives = UserSyncService.filterActive(deduped);
        // active=Y 인 사용자 수 확인 (A1002, A1006은 N)
        assertThat(actives).extracting(XOrgUser::isActive).containsOnly(true);

        Map<String, Integer> countByDept = UserSyncService.countByDept(actives);
        // 빈 deptCode(공백)도 키로 집계됨
        assertThat(countByDept.get("D001")).isEqualTo(1);
        assertThat(countByDept.get("D002")).isEqualTo(1);
        assertThat(countByDept.get("")).isEqualTo(1); // A1004
    }
}
