package demo;

import java.util.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class Drive {
    private final JdbcTemplate db;
    public Drive(JdbcTemplate db) { this.db = db; }
    public static void main(String[] args) { SpringApplication.run(Drive.class, args); }

    @GetMapping("/api/files")
    public List<Map<String,Object>> files(@RequestParam(defaultValue="0") long parent) {
        return db.queryForList("SELECT id, original_name AS title, type, length AS size FROM tb_file " +
            "WHERE parent_id=? AND is_valid=1 ORDER BY type,id", parent);
    }
}
