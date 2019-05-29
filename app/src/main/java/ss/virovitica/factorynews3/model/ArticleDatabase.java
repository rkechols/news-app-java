package ss.virovitica.factorynews3.model;

import javax.inject.Singleton;

@Singleton
public class ArticleDatabase implements IArticleDatabase {
    //members
    //TODO: implement Realm

    //functions

    //***IArticleDatabase***//

    @Override
    public Article[] getArticles() {
        return new Article[0];
    }

    @Override
    public void setArticles(Article[] articles) {

    }
}
