package com.yh.orgsync.parser;

import com.yh.orgsync.domain.XOrgUser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class FileParser {
    private FileParser() {}

    /**
     * 포맷: empNo|name|deptCode|active(Y/N)
     * - 공백 라인/주석(# 시작)은 무시
     * - 필수값(empNo, name) 없으면 스킵
     */
    public static List<XOrgUser> parse(String path) throws IOException {
        List<XOrgUser> result = new ArrayList<XOrgUser>();
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(path));
            String line;
            int lineNo = 0;

            while ((line = br.readLine()) != null) {
                lineNo++;
                if (line.trim().length() == 0) continue;
                if (line.startsWith("#")) continue;

                String[] t = line.split("\\|", -1); // 빈 칼럼도 유지
                if (t.length < 4) {
                    System.err.println("[WARN] Invalid column count at line " + lineNo + ": " + line);
                    continue;
                }

                String empNo = safeTrim(t[0]);
                String name  = safeTrim(t[1]);
                String dept  = safeTrim(t[2]);
                String activeFlag = safeTrim(t[3]);

                if (empNo.length() == 0 || name.length() == 0) {
                    System.err.println("[WARN] Missing required fields at line " + lineNo + ": " + line);
                    continue;
                }

                boolean active = "Y".equalsIgnoreCase(activeFlag);

                XOrgUser u = new XOrgUser(empNo, name, dept, active);
                result.add(u);
            }
        } finally {
            if (br != null) {
                br.close();
            }
        }
        return result;
    }

    private static String safeTrim(String s) {
        if (s == null) return "";
        String v = s.trim();
        return v;
    }
}
