import android.content.Context;
import android.util.Log;
import android.view.View;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.lab05.Converters;
import com.example.lab05.NoteDao;
import com.example.lab05.NoteEntity;

@Database(entities = {NoteEntity.class}, version = 1)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {
    public abstract NoteDao noteDao();

    private static volatile AppDatabase INSTANCE;
    public static final String FORCE_COMPILE = "trigger Room compiler";


    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            Log.i("AppDatabase","AAAAAA");
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "note_database"
                    )
                    .build();
        }
        return INSTANCE;
    }

}