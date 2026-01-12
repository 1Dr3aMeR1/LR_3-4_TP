package patterns.builder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SqlQueryBuilder {
    private final List<String> columns = new ArrayList<>();
    private String table;
    private final List<String> whereConditions = new ArrayList<>();
    private String orderBy;
    private Integer limit;

    public SqlQueryBuilder select(String... cols) {
        if (cols != null) columns.addAll(Arrays.asList(cols));
        return this;
    }

    public SqlQueryBuilder from(String table) {
        this.table = table;
        return this;
    }

    public SqlQueryBuilder where(String condition) {
        if (condition != null && !condition.isBlank()) {
            whereConditions.add(condition);
        }
        return this;
    }

    public SqlQueryBuilder orderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public SqlQueryBuilder limit(int limit) {
        this.limit = limit;
        return this;
    }

    public SqlQuery build() {
        return new SqlQuery(
                List.copyOf(columns),
                table,
                List.copyOf(whereConditions),
                orderBy,
                limit
        );
    }
}