package in.strike.FilterDemoApplication.configuration;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.strike.FilterDemoApplication.filter.DummyFilter;

@Configuration
public class FilterConfiguration {


    @Bean
    public FilterRegistrationBean<DummyFilter> dummyFilterBean(){

        FilterRegistrationBean<DummyFilter> filterRegistrationBean= new FilterRegistrationBean<>();

        filterRegistrationBean.setFilter(new DummyFilter());

        filterRegistrationBean.setOrder(1);
        filterRegistrationBean.addUrlPatterns("/api/*","/student/*");

        return filterRegistrationBean;

    }
    
}
