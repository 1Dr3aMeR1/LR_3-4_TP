package patterns.builder;

import java.util.List;
import java.util.StringJoiner;

public class SqlQuery {
    private final List<String> columns;
    private final String table;
    private final List<String> whereConditions;
    private final String orderBy;
    private final Integer limit;

    SqlQuery(List<String> columns, String table, List<String> whereConditions, String orderBy, Integer limit) {
        this.columns = columns;
        this.table = table;
        this.whereConditions = whereConditions;
        this.orderBy = orderBy;
        this.limit = limit;
    }

    public String toSql() {
        StringBuilder sb = new StringBuilder();

        if (columns == null || columns.isEmpty()) {
            sb.append("SELECT *");
        } else {
            StringJoiner sj = new StringJoiner(", ");
            for (String c : columns) sj.add(c);
            sb.append("SELECT ").append(sj);
        }

        sb.append(" FROM ").append(table);

        if (whereConditions != null && !whereConditions.isEmpty()) {
            StringJoiner sj = new StringJoiner(" AND ");
            for (String cond : whereConditions) sj.add(cond);
            sb.append(" WHERE ").append(sj);
        }

        if (orderBy != null && !orderBy.isBlank()) {
            sb.append(" ORDER BY ").append(orderBy);
        }

        if (limit != null) {
            sb.append(" LIMIT ").append(limit);
        }

        sb.append(";");
        return sb.toString();
    }
}