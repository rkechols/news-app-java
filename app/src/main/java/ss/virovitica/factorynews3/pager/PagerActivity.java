package ss.virovitica.factorynews3.pager;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import ss.virovitica.factorynews3.adapter.ArticlePagerAdapter;

public class PagerActivity extends AppCompatActivity {
    //constants
    private static final String EXTRA_ARTICLE_FOCUS_INDEX = "ss.virovitica.factorynews3.pager.PagerActivity.EXTRA_ARTICLE_FOCUS_INDEX";
    private static final String KEY_CURRENT_ARTICLE_INDEX = "ss.virovitica.factorynews3.pager.PagerActivity.KEY_CURRENT_ARTICLE_INDEX";

    //members
    private ArticlePagerAdapter mAdapter;
    private ViewPager mPager;

    //functions

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        int currentArticleIndex = mPager.getCurrentItem();
        outState.putInt(KEY_CURRENT_ARTICLE_INDEX, currentArticleIndex);
        super.onSaveInstanceState(outState);
    }

    public static Intent newIntent(Context context, int articleIndex){
        Intent intent = new Intent(context, PagerActivity.class);
        intent.putExtra(EXTRA_ARTICLE_FOCUS_INDEX, articleIndex);
        return intent;
    }
}
