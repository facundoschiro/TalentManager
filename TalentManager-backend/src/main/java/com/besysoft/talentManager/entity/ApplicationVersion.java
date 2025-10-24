package com.besysoft.talentManager.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class ApplicationVersion {

        @Id
        private Long id;
        private String appName;
        private String version;

        public ApplicationVersion() {
        }

        public ApplicationVersion(Long id, String appName, String version) {
                this.id = id;
                this.appName = appName;
                this.version = version;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getAppName() {
                return appName;
        }

        public void setAppName(String appName) {
                this.appName = appName;
        }

        public String getVersion() {
                return version;
        }

        public void setVersion(String version) {
                this.version = version;
        }
}
