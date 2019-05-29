package ss.virovitica.factorynews3.pager;

import ss.virovitica.factorynews3.general.Listener;
import ss.virovitica.factorynews3.model.IArticleDatabase;

public class PagerPresenter implements IPagerPresenter, Listener {
    //members
    private IPagerView mView; //TODO
    private IPagerInteractor mInteractor; //TODO
    private IArticleDatabase mDatabase; //TODO

    //functions

    //***IPagerPresenter***//

    @Override
    public void getArticles() {
        mInteractor.getArticles(this);
    }

    @Override
    public void showLoadingDialog() {
        mView.showLoadingDialog();
    }

    @Override
    public void hideLoadingDialog() {
        mView.hideLoadingDialog();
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
}
