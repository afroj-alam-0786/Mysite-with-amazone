package com.mysite.core.models;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class HeaderModel {

    @SlingObject
    private Resource resource;

    // Logo Link from Dialog
    @ValueMapValue
    private String logoLink;
    

    @ChildResource(name = "navigationItems")
    private Resource navItemsRes;

    private List<NavItem> navigationItems = new ArrayList<>();

    @PostConstruct
    protected void init() {

        if (navItemsRes != null) {
            for (Resource itemRes : navItemsRes.getChildren()) {

                ValueMap vm = itemRes.getValueMap();

                String title = vm.get("title", "");
                String link = vm.get("link", "");

                navigationItems.add(new NavItem(title, link));
            }
        }
    }

    public List<NavItem> getNavigationItems() {
        return navigationItems;
    }

    // Getter for logoLink
    public String getLogoLink() {
        return logoLink;
    }

    // Navigation Item Class
    public static class NavItem {

        private final String title;
        private final String link;

        public NavItem(String title, String link) {
            this.title = title;
            this.link = link;
        }

        public String getTitle() {
            return title;
        }

        public String getLink() {
            return link;
        }
    }
}
