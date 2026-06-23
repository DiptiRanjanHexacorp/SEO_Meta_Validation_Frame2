package models;

public class ComparisonResult {

    private String pageName;
    private String stagingUrl;
    private String productionUrl;

    private MetaData stagingData;
    private MetaData productionData;

    public ComparisonResult(String pageName,
                            String stagingUrl,
                            String productionUrl,
                            MetaData stagingData,
                            MetaData productionData) {

        this.pageName = pageName;
        this.stagingUrl = stagingUrl;
        this.productionUrl = productionUrl;
        this.stagingData = stagingData;
        this.productionData = productionData;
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

    public MetaData getStagingData() {
        return stagingData;
    }

    public MetaData getProductionData() {
        return productionData;
    }
}