package cn.zenghui.x.infrastructure.config;

import cn.zenghui.x.domain.form.repository.IFormRepository;
import cn.zenghui.x.domain.form.repository.IFormSubmissionRepository;
import cn.zenghui.x.domain.form.service.FormDomainService;
import cn.zenghui.x.domain.form.service.FormSubmitDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 领域服务配置
 */
@Configuration
public class DomainServiceConfig {

    @Bean
    public FormDomainService formDomainService(IFormRepository formRepository) {
        return new FormDomainService(formRepository);
    }

    @Bean
    public FormSubmitDomainService formSubmitDomainService(IFormRepository formRepository,
                                                           IFormSubmissionRepository submissionRepository) {
        return new FormSubmitDomainService(formRepository, submissionRepository);
    }
}