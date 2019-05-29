package ss.virovitica.factorynews3.model;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ArticleDatabase implements IArticleDatabase {
    //members
    //TODO: implement Realm
    private Article[] mArticles;

    @Inject
    ArticleDatabase(){
        mArticles = new Article[0];
    }

    //functions

    //***IArticleDatabase***//

    @Override
    public Article[] getArticles() {
        return mArticles;
    }

    @Override
    public void setArticles(Article[] articles) {
        mArticles = articles;
    }
}
