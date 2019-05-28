package ss.virovitica.factorynews3.article;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import ss.virovitica.factorynews3.R;
import ss.virovitica.factorynews3.model.Article;
import ss.virovitica.factorynews3.utility.ErrorDialogFragment;

/**
 * fragment which displays a single article in full
 */
public class ArticleFragment extends Fragment implements IArticleView {
    //constants
    private static final String KEY_ARTICLE_FOCUS = "edu.echols.bluefactorynews.view.fragment.KEY_ARTICLE_FOCUS";
    public static final String ERROR_DIALOG = "echols.errorDialog";
    //members
    private int mPageNumber;
    private IArticlePresenter mPresenter; //TODO

    //functions

    public static ArticleFragment newInstance(int articleIndex){
        ArticleFragment newFragment = new ArticleFragment(); //TODO
        Bundle args = new Bundle(); //TODO
        args.putInt(KEY_ARTICLE_FOCUS, articleIndex);
        newFragment.setArguments(args);
        return newFragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mPageNumber = getArguments() != null ? getArguments().getInt(KEY_ARTICLE_FOCUS) : 0;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_article, container, false);
        //grab the views
        ImageView topImage = v.findViewById(R.id.top_image);
        TextView titleText = v.findViewById(R.id.title_text);
        TextView bodyText = v.findViewById(R.id.body_text);
        Article article = getArticle(mPageNumber);
        if(article != null){
            //load the article image and text
            Glide.with(this).load(article.getImageURLString()).into(topImage);
            titleText.setText(article.getTitle());
            bodyText.setText(article.getDescription());
        }
        else{ //no article to display
            if(getActivity() != null) {
                ErrorDialogFragment errorDialog = new ErrorDialogFragment(); //TODO
                errorDialog.show(getActivity().getSupportFragmentManager(), ERROR_DIALOG);
            }
        }
        return v;
    }

    //***IArticleView***//

    @Override
    public Context getViewContext() {
        return getContext();
    }

    @Override
    public String getResString(int id) {
        return getString(id);
    }
}
