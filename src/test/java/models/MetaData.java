package models;

public class MetaData 
{

private String title;
private String metaDescription;
private String canonical;
private String robots;

private String ogTitle;
private String ogDescription;
private String ogUrl;
private String ogImage;

private String twitterTitle;
private String twitterDescription;
private String twitterImage;

private String h1;

public String getTitle() {
	return title;
}

public void setTitle(String title) {
	this.title = title;
}

public String getMetaDescription() {
	return metaDescription;
}

public void setMetaDescription(String metaDescription) {
	this.metaDescription = metaDescription;
}

public String getCanonical() {
	return canonical;
}

public void setCanonical(String canonical) {
	this.canonical = canonical;
}

public String getRobots() {
	return robots;
}

public void setRobots(String robots) {
	this.robots = robots;
}

public String getOgTitle() {
	return ogTitle;
}

public void setOgTitle(String ogTitle) {
	this.ogTitle = ogTitle;
}

public String getOgDescription() {
	return ogDescription;
}

public void setOgDescription(String ogDescription) {
	this.ogDescription = ogDescription;
}

public String getOgUrl() {
	return ogUrl;
}

public void setOgUrl(String ogUrl) {
	this.ogUrl = ogUrl;
}

public String getOgImage() {
	return ogImage;
}

public void setOgImage(String ogImage) {
	this.ogImage = ogImage;
}

public String getTwitterTitle() {
	return twitterTitle;
}

public void setTwitterTitle(String twitterTitle) {
	this.twitterTitle = twitterTitle;
}

public String getTwitterDescription() {
	return twitterDescription;
}

public void setTwitterDescription(String twitterDescription) {
	this.twitterDescription = twitterDescription;
}

public String getTwitterImage() {
	return twitterImage;
}

public void setTwitterImage(String twitterImage) {
	this.twitterImage = twitterImage;
}

public String getH1() {
	return h1;
}

public void setH1(String h1) {
	this.h1 = h1;
}
@Override
public String toString() {
    return "MetaData{" +
            "title='" + title + '\'' +
            ", metaDescription='" + metaDescription + '\'' +
            ", canonical='" + canonical + '\'' +
            ", robots='" + robots + '\'' +
            ", ogTitle='" + ogTitle + '\'' +
            ", ogDescription='" + ogDescription + '\'' +
            ", ogUrl='" + ogUrl + '\'' +
            ", ogImage='" + ogImage + '\'' +
            ", twitterTitle='" + twitterTitle + '\'' +
            ", twitterDescription='" + twitterDescription + '\'' +
            ", twitterImage='" + twitterImage + '\'' +
            ", h1='" + h1 + '\'' +
            '}';
}


}

