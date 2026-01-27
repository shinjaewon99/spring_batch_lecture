package com.demo.spring_batch.batch.job.api;

import com.demo.spring_batch.batch.domain.ProductVO;
import com.demo.spring_batch.batch.rowmapper.ProductRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QueryGenerator {

    public static ProductVO[] getProductList(DataSource dataSource) {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        List<ProductVO> proudctList = jdbcTemplate.query("select type from product group by type", new ProductRowMapper() {
            @Override
            public ProductVO mapRow(final ResultSet rs, final int rowNum) throws SQLException {
                return ProductVO.builder().type(rs.getString("type")).build();
            }
        });

        return proudctList.toArray(new ProductVO[]{});
    }

    public static Map<String, Object> getParameterForQuery(final String parameter, final String value) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(parameter, value);
        return parameters;
    }
}
