package ss.virovitica.factorynews3.model;

import javax.inject.Inject;
import javax.inject.Singleton;
import io.realm.Realm;
import io.realm.RealmResults;

@Singleton
public class ArticleDatabase implements IArticleDatabase {
    //members
    private Realm mRealm;

    @Inject
    ArticleDatabase(){}

    //functions

    //***IArticleDatabase***//

    @Override
    public Article[] getArticles() {
        mRealm = Realm.getDefaultInstance();
        final RealmResults<ArticlesStorage> result = mRealm.where(ArticlesStorage.class).findAll();
        ArticlesStorage storage = result.first();
        mRealm.close();
        if(storage == null){
            return new Article[0];
        }
        return storage.getArticles();
    }

    @Override
    public void setArticles(ArticlesStorage articles) {
        mRealm = Realm.getDefaultInstance();
        mRealm.beginTransaction();
        mRealm.insert(articles);
        mRealm.commitTransaction();
        mRealm.close();
    }
}
