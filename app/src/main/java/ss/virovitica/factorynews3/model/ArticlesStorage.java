package ss.virovitica.factorynews3.model;

/**
 * a data container that stores Articles and related data
 */
public class ArticlesStorage {
    //members
    private String status;
    private String source;
    private String sortBy;
    private Article[] articles;

    //getters
    public String getStatus() {
        return status;
    }
    public String getSource() {
        return source;
    }
    public String getSortBy() {
        return sortBy;
    }
    public Article[] getArticles() {
        return articles;
    }
}
