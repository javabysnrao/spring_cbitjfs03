package com.cbit.springcore_app2;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.core.io.FileSystemResource;

public class App {
    public static void main(String[] args) {
       DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
       XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(beanFactory);
       reader.loadBeanDefinitions(new FileSystemResource("src/main/resources/beans.xml"));
       
       Student s = beanFactory.getBean("st", Student.class);
       s.displayStudentInfo();
       
    }
}
