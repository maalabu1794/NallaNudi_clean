package com.nallanudi.app.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nallanudi.app.data.model.GlossaryTerm;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class GlossaryDao_Impl implements GlossaryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<GlossaryTerm> __insertionAdapterOfGlossaryTerm;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSavedStatus;

  public GlossaryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfGlossaryTerm = new EntityInsertionAdapter<GlossaryTerm>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `glossary_terms` (`id`,`englishTerm`,`kannadaTerm`,`kannadaExplanation`,`pronunciation`,`subject`,`example`,`isSaved`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final GlossaryTerm entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getEnglishTerm());
        statement.bindString(3, entity.getKannadaTerm());
        statement.bindString(4, entity.getKannadaExplanation());
        statement.bindString(5, entity.getPronunciation());
        statement.bindString(6, entity.getSubject());
        statement.bindString(7, entity.getExample());
        final int _tmp = entity.isSaved() ? 1 : 0;
        statement.bindLong(8, _tmp);
      }
    };
    this.__preparedStmtOfUpdateSavedStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE glossary_terms SET isSaved = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<GlossaryTerm> terms,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfGlossaryTerm.insert(terms);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final GlossaryTerm term, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfGlossaryTerm.insert(term);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSavedStatus(final int id, final boolean saved,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSavedStatus.acquire();
        int _argIndex = 1;
        final int _tmp = saved ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateSavedStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<GlossaryTerm>> search(final String query) {
    final String _sql = "SELECT * FROM glossary_terms WHERE englishTerm LIKE '%' || ? || '%' OR kannadaTerm LIKE '%' || ? || '%' ORDER BY englishTerm ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    return __db.getInvalidationTracker().createLiveData(new String[] {"glossary_terms"}, false, new Callable<List<GlossaryTerm>>() {
      @Override
      @Nullable
      public List<GlossaryTerm> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEnglishTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "englishTerm");
          final int _cursorIndexOfKannadaTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTerm");
          final int _cursorIndexOfKannadaExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaExplanation");
          final int _cursorIndexOfPronunciation = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciation");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfExample = CursorUtil.getColumnIndexOrThrow(_cursor, "example");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final List<GlossaryTerm> _result = new ArrayList<GlossaryTerm>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GlossaryTerm _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEnglishTerm;
            _tmpEnglishTerm = _cursor.getString(_cursorIndexOfEnglishTerm);
            final String _tmpKannadaTerm;
            _tmpKannadaTerm = _cursor.getString(_cursorIndexOfKannadaTerm);
            final String _tmpKannadaExplanation;
            _tmpKannadaExplanation = _cursor.getString(_cursorIndexOfKannadaExplanation);
            final String _tmpPronunciation;
            _tmpPronunciation = _cursor.getString(_cursorIndexOfPronunciation);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpExample;
            _tmpExample = _cursor.getString(_cursorIndexOfExample);
            final boolean _tmpIsSaved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp != 0;
            _item = new GlossaryTerm(_tmpId,_tmpEnglishTerm,_tmpKannadaTerm,_tmpKannadaExplanation,_tmpPronunciation,_tmpSubject,_tmpExample,_tmpIsSaved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<GlossaryTerm>> getBySubject(final String subject) {
    final String _sql = "SELECT * FROM glossary_terms WHERE subject = ? ORDER BY englishTerm ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, subject);
    return __db.getInvalidationTracker().createLiveData(new String[] {"glossary_terms"}, false, new Callable<List<GlossaryTerm>>() {
      @Override
      @Nullable
      public List<GlossaryTerm> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEnglishTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "englishTerm");
          final int _cursorIndexOfKannadaTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTerm");
          final int _cursorIndexOfKannadaExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaExplanation");
          final int _cursorIndexOfPronunciation = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciation");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfExample = CursorUtil.getColumnIndexOrThrow(_cursor, "example");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final List<GlossaryTerm> _result = new ArrayList<GlossaryTerm>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GlossaryTerm _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEnglishTerm;
            _tmpEnglishTerm = _cursor.getString(_cursorIndexOfEnglishTerm);
            final String _tmpKannadaTerm;
            _tmpKannadaTerm = _cursor.getString(_cursorIndexOfKannadaTerm);
            final String _tmpKannadaExplanation;
            _tmpKannadaExplanation = _cursor.getString(_cursorIndexOfKannadaExplanation);
            final String _tmpPronunciation;
            _tmpPronunciation = _cursor.getString(_cursorIndexOfPronunciation);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpExample;
            _tmpExample = _cursor.getString(_cursorIndexOfExample);
            final boolean _tmpIsSaved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp != 0;
            _item = new GlossaryTerm(_tmpId,_tmpEnglishTerm,_tmpKannadaTerm,_tmpKannadaExplanation,_tmpPronunciation,_tmpSubject,_tmpExample,_tmpIsSaved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<GlossaryTerm>> getSavedTerms() {
    final String _sql = "SELECT * FROM glossary_terms WHERE isSaved = 1 ORDER BY englishTerm ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"glossary_terms"}, false, new Callable<List<GlossaryTerm>>() {
      @Override
      @Nullable
      public List<GlossaryTerm> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEnglishTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "englishTerm");
          final int _cursorIndexOfKannadaTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTerm");
          final int _cursorIndexOfKannadaExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaExplanation");
          final int _cursorIndexOfPronunciation = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciation");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfExample = CursorUtil.getColumnIndexOrThrow(_cursor, "example");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final List<GlossaryTerm> _result = new ArrayList<GlossaryTerm>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GlossaryTerm _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEnglishTerm;
            _tmpEnglishTerm = _cursor.getString(_cursorIndexOfEnglishTerm);
            final String _tmpKannadaTerm;
            _tmpKannadaTerm = _cursor.getString(_cursorIndexOfKannadaTerm);
            final String _tmpKannadaExplanation;
            _tmpKannadaExplanation = _cursor.getString(_cursorIndexOfKannadaExplanation);
            final String _tmpPronunciation;
            _tmpPronunciation = _cursor.getString(_cursorIndexOfPronunciation);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpExample;
            _tmpExample = _cursor.getString(_cursorIndexOfExample);
            final boolean _tmpIsSaved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp != 0;
            _item = new GlossaryTerm(_tmpId,_tmpEnglishTerm,_tmpKannadaTerm,_tmpKannadaExplanation,_tmpPronunciation,_tmpSubject,_tmpExample,_tmpIsSaved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getRandomTerm(final Continuation<? super GlossaryTerm> $completion) {
    final String _sql = "SELECT * FROM glossary_terms ORDER BY RANDOM() LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<GlossaryTerm>() {
      @Override
      @Nullable
      public GlossaryTerm call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEnglishTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "englishTerm");
          final int _cursorIndexOfKannadaTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTerm");
          final int _cursorIndexOfKannadaExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaExplanation");
          final int _cursorIndexOfPronunciation = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciation");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfExample = CursorUtil.getColumnIndexOrThrow(_cursor, "example");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final GlossaryTerm _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEnglishTerm;
            _tmpEnglishTerm = _cursor.getString(_cursorIndexOfEnglishTerm);
            final String _tmpKannadaTerm;
            _tmpKannadaTerm = _cursor.getString(_cursorIndexOfKannadaTerm);
            final String _tmpKannadaExplanation;
            _tmpKannadaExplanation = _cursor.getString(_cursorIndexOfKannadaExplanation);
            final String _tmpPronunciation;
            _tmpPronunciation = _cursor.getString(_cursorIndexOfPronunciation);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpExample;
            _tmpExample = _cursor.getString(_cursorIndexOfExample);
            final boolean _tmpIsSaved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp != 0;
            _result = new GlossaryTerm(_tmpId,_tmpEnglishTerm,_tmpKannadaTerm,_tmpKannadaExplanation,_tmpPronunciation,_tmpSubject,_tmpExample,_tmpIsSaved);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<GlossaryTerm>> getSavedForFlashcard() {
    final String _sql = "SELECT * FROM glossary_terms WHERE isSaved = 1 ORDER BY RANDOM()";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"glossary_terms"}, false, new Callable<List<GlossaryTerm>>() {
      @Override
      @Nullable
      public List<GlossaryTerm> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEnglishTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "englishTerm");
          final int _cursorIndexOfKannadaTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTerm");
          final int _cursorIndexOfKannadaExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaExplanation");
          final int _cursorIndexOfPronunciation = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciation");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfExample = CursorUtil.getColumnIndexOrThrow(_cursor, "example");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final List<GlossaryTerm> _result = new ArrayList<GlossaryTerm>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GlossaryTerm _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEnglishTerm;
            _tmpEnglishTerm = _cursor.getString(_cursorIndexOfEnglishTerm);
            final String _tmpKannadaTerm;
            _tmpKannadaTerm = _cursor.getString(_cursorIndexOfKannadaTerm);
            final String _tmpKannadaExplanation;
            _tmpKannadaExplanation = _cursor.getString(_cursorIndexOfKannadaExplanation);
            final String _tmpPronunciation;
            _tmpPronunciation = _cursor.getString(_cursorIndexOfPronunciation);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpExample;
            _tmpExample = _cursor.getString(_cursorIndexOfExample);
            final boolean _tmpIsSaved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp != 0;
            _item = new GlossaryTerm(_tmpId,_tmpEnglishTerm,_tmpKannadaTerm,_tmpKannadaExplanation,_tmpPronunciation,_tmpSubject,_tmpExample,_tmpIsSaved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM glossary_terms";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<GlossaryTerm>> getAll() {
    final String _sql = "SELECT * FROM glossary_terms ORDER BY englishTerm ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"glossary_terms"}, false, new Callable<List<GlossaryTerm>>() {
      @Override
      @Nullable
      public List<GlossaryTerm> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEnglishTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "englishTerm");
          final int _cursorIndexOfKannadaTerm = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaTerm");
          final int _cursorIndexOfKannadaExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaExplanation");
          final int _cursorIndexOfPronunciation = CursorUtil.getColumnIndexOrThrow(_cursor, "pronunciation");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfExample = CursorUtil.getColumnIndexOrThrow(_cursor, "example");
          final int _cursorIndexOfIsSaved = CursorUtil.getColumnIndexOrThrow(_cursor, "isSaved");
          final List<GlossaryTerm> _result = new ArrayList<GlossaryTerm>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GlossaryTerm _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpEnglishTerm;
            _tmpEnglishTerm = _cursor.getString(_cursorIndexOfEnglishTerm);
            final String _tmpKannadaTerm;
            _tmpKannadaTerm = _cursor.getString(_cursorIndexOfKannadaTerm);
            final String _tmpKannadaExplanation;
            _tmpKannadaExplanation = _cursor.getString(_cursorIndexOfKannadaExplanation);
            final String _tmpPronunciation;
            _tmpPronunciation = _cursor.getString(_cursorIndexOfPronunciation);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpExample;
            _tmpExample = _cursor.getString(_cursorIndexOfExample);
            final boolean _tmpIsSaved;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSaved);
            _tmpIsSaved = _tmp != 0;
            _item = new GlossaryTerm(_tmpId,_tmpEnglishTerm,_tmpKannadaTerm,_tmpKannadaExplanation,_tmpPronunciation,_tmpSubject,_tmpExample,_tmpIsSaved);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
