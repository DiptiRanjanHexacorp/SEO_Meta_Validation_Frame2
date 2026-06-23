package models;

public class UrlPair {

    private String pageName;
    private String stagingUrl;
    private String productionUrl;

    public UrlPair(String pageName, String stagingUrl, String productionUrl) {
        this.pageName = pageName;
        this.stagingUrl = stagingUrl;
        this.productionUrl = productionUrl;
    }

    public String getPageName() {
        return pageName;
    }

    public String getStagingUrl() {
        return stagingUrl;
    }

    public String getProductionUrl() {
        return productionUrl;
    }
}