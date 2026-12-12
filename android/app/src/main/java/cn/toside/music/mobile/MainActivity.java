// Modified for unofficial LX Music TV by ryeq2, 2026-12-12. See MODIFICATIONS.md.
package cn.toside.music.mobile;
import android.os.Bundle;
import android.content.pm.ActivityInfo;
import com.reactnativenavigation.NavigationActivity;
public class MainActivity extends NavigationActivity {
  private boolean isTVBuild() { return BuildConfig.APPLICATION_ID.endsWith(".tv"); }
  @Override public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    if (isTVBuild()) setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
  }
  @Override public void setRequestedOrientation(int requestedOrientation) {
    super.setRequestedOrientation(isTVBuild() ? ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE : requestedOrientation);
  }
}
