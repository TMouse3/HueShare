package com.backend.HueShare.config;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

public class CustomNamingStrategy extends PhysicalNamingStrategyStandardImpl {
    
    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment context) {
        // Giữ nguyên tên bảng như trong @Table annotation, không chuyển thành lowercase
        if (name != null) {
            return new Identifier(name.getText(), false); // false = không quote
        }
        return name;
    }
    
    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment context) {
        // Giữ nguyên tên cột như trong @Column annotation
        if (name != null) {
            return new Identifier(name.getText(), false);
        }
        return name;
    }
}
