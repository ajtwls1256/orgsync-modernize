package com.yh.orgsync;

import com.yh.orgsync.domain.XOrgUser;
import com.yh.orgsync.parser.FileParser;
import com.yh.orgsync.service.UserSyncService;

import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {
        String path = args.length > 0 ? args[0] : "src/test/resources/users.txt";

        List<XOrgUser> users = FileParser.parse(path);

        // 중복 제거(사번 기준, 최초 기록 우선)
        List<XOrgUser> deduped = UserSyncService.distinctByEmpNo(users);

        // 활성 사용자만
        List<XOrgUser> actives = UserSyncService.filterActive(deduped);

        Map<String, Integer> countByDept = UserSyncService.countByDept(actives);

        System.out.println("Total parsed     : " + users.size());
        System.out.println("After dedup (emp): " + deduped.size());
        System.out.println("Active only      : " + actives.size());
        System.out.println("Count by dept    : " + countByDept);
    }
}
