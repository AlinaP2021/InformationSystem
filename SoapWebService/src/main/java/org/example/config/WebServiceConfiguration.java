package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.XsdSchema;

@Configuration(proxyBeanMethods = false)
public class WebServiceConfiguration {

    @Bean(name = "organizations")
    public DefaultWsdl11Definition organizationWsdlDefinition(XsdSchema organization) {
        final DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("OrganizationPort");
        wsdl11Definition.setSchema(organization);
        return wsdl11Definition;
    }

}
