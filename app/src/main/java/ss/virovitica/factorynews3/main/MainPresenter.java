package ss.virovitica.factorynews3.main;

import ss.virovitica.factorynews3.general.Listener;
import ss.virovitica.factorynews3.model.IArticleDatabase;

public class MainPresenter implements IMainPresenter, Listener {
    //members
    private IMainView mView; //TODO
    private IMainInteractor mInteractor; //TODO
    private IArticleDatabase mDatabase; //TODO

    //functions

    //***IMainPresenter***//

    @Override
    public void getArticles() {
        mInteractor.getArticles(this);
    }

    @Override
    public void unsubscribe() {
        mInteractor.unsubscribe();
    }

    //***Listener***//

    @Override
    public void onSuccess() {
        mView.setArticles(mDatabase.getArticles());
    }

    @Override
    public void onError() {
        mView.showErrorDialog();
    }

    @Override
    public void showLoadingDialog() {
        mView.showLoadingDialog();
    }

    @Override
    public void hideLoadingDialog() {
        mView.hideLoadingDialog();
    }
}
