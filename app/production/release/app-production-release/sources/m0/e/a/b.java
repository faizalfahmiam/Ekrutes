package m0.e.a;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.chaos.view.PinView;

public class b implements ActionMode.Callback {
    public b(PinView pinView) {
    }

    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return false;
    }

    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }

    public void onDestroyActionMode(ActionMode actionMode) {
    }

    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
