package com.anishKumar.learnSpringBoot;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@ConfigurationProperties(prefix = "db")
@Component
public class Configurations {
        private String type;
        public String getType(){
            return type;
        }
        public void setType(String type){
            this.type=type;
        }


}
