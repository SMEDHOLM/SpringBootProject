package SpringBootProject.models;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "posts")
public class Posts {
    @Id
    private String id;
    private String title;
    private String text;
    private String[] tags;
    private int viewsCount;
    private String imageUrl;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String[] getTags() {
        return tags;
    }

    public void setTags(String[] tags) {
        this.tags = tags;
    }

    public int getViewsCount() {
        return viewsCount;
    }

    public void setViewsCount(int viewsCount) {
        this.viewsCount = viewsCount;
 
    }

    


    public Posts( String title, String text, String[] tags, int viewsCount, String imageUrl) {
        this.title = title;
        this.text = text;
        this.tags = tags;
        this.viewsCount = viewsCount;
        this.imageUrl = imageUrl;
    }

    public Posts() {
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
}
