package com.pagoda.job.common.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;

import javax.sql.DataSource;

@Configuration
@PropertySources({@PropertySource("classpath:application.yml")})
@MapperScan(basePackages = {"com.pagoda.job.**.mapper"}, sqlSessionFactoryRef = "oracleSqlSessionFactory")
public class OracleDataSourceConfig {
    //public static String JDBC_URL;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private Environment env;

    @Primary
    @Bean(name = "oracleHikariConfig")
    @ConfigurationProperties(prefix = "spring.oracle.datasource.hikari")
    @Profile({"local", "dev", "prd"})
    public HikariConfig oracleHikariConfig() {
        return new HikariConfig();
    }

    @Primary
    @Bean(name = "oracleDataSource")
    @Profile({"local", "dev" , "prd"})
    public DataSource oracleDataSource() {
        return new HikariDataSource(oracleHikariConfig());
    }



    // Datasource 주입
    @Primary
    @Bean(name = "oracleSqlSessionFactory")
    public SqlSessionFactory oracleSqlSessionFactory(@Qualifier("oracleDataSource") DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(dataSource);
        sqlSessionFactoryBean.setMapperLocations(applicationContext.getResources("classpath:mapper/oracle/**/*.xml"));
        sqlSessionFactoryBean.setConfigLocation(applicationContext.getResource("classpath:mapper/mybatis-config.xml"));
        return sqlSessionFactoryBean.getObject();
    }

    // SqlSessionTemplate 생성
    @Primary
    @Bean(name = "oracleSqlSessionTemplate")
    public static SqlSessionTemplate oracleSqlSessionTemplate(@Qualifier("oracleSqlSessionFactory") SqlSessionFactory sqlSessionFactory) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }

    // 트랜잭션 관리
    @Primary
    @Bean(name = "oracleTransactionManager")
    public DataSourceTransactionManager oracleTransactionManager(@Qualifier("oracleDataSource") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

}

