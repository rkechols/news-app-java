package ss.virovitica.factorynews3.model;

import javax.inject.Inject;
import javax.inject.Singleton;
import io.realm.Realm;
import io.realm.RealmResults;

@Singleton
public class ArticleDatabase implements IArticleDatabase {
    //members
    private Realm mRealm = Realm.getDefaultInstance();
    private ArticlesStorage mArticles;

    @Inject
    ArticleDatabase(){}

    //functions

    //***IArticleDatabase***//

    @Override
    public Article[] getArticles() {
        /*final RealmResults<ArticlesStorage> result = mRealm.where(ArticlesStorage.class).findAll();
        ArticlesStorage storage = result.first();
        if(storage == null){
            return new Article[0];
        }
        return storage.getArticles();*/ //TODO
        return mArticles.getArticles();
    }

    @Override
    public void setArticles(ArticlesStorage articles) {
        //TRANSACTION
        //mRealm.copyToRealm(articles); //TODO
        mArticles = articles;
    }
}
