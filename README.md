<div dir="rtl">

# מטלה 3: Hypernym Detection

המערכת לומדת לזהות זוגות מילים שבהם המילה השנייה היא hypernym של הראשונה (למשל dog ו-animal), לפי המסלולים ביניהן בעצי תלויות. להגשה עד 14/1.

## מי עושה מה

| שותף | קבצים | משימות |
| --- | --- | --- |
| **א** | `parta/` | קריאת Biarcs, חילוץ מסלולים, Job 1 |
| **ב** | `partb/`, `classifier/` | הכנת הזוגות המתויגים, Job 2, תוכנית ראשית, מסווג וניתוח שגיאות |
| **שניכם** | `common/`, `samples/`, `docs/` | משנים את `common/` רק בהסכמה |

כל מקום שצריך להשלים מסומן ב-`TODO` עם מספר המשימה. למציאת כולם: `grep -rn "TODO" src classifier`

### שותף א

- [ ] **א1** `BiarcsLine.parse`: פירוק שורה לעץ
- [ ] **א2** `PathExtractor.extract`: המסלול הקצר בין כל שני שמות עצם
- [ ] **א3** `Job1` ו-`PathPairKey`: סכימה וסינון לפי DPMin
- [ ] **א4** בדיקה מול `samples/features-expected-dpmin2.txt`
- [ ] **א5** הרצה על 10 קבצים, בחירת DPMin והעברת הפלט לשותף ב. אחרי החיבור, ההרצה הגדולה
- [ ] **א6** Design ו-Communication של Job 1

### שותף ב

- [ ] **ב1** `make_fake_features.py`: נתונים מלאכותיים
- [ ] **ב2** `LabeledPairs.load`: קריאה וניקוי של `hypernym.txt`
- [ ] **ב3** `Job2`: וקטור לכל זוג מתויג
- [ ] **ב4** `train.py`: 10-fold עם Precision, Recall ו-F1
- [ ] **ב5** `Main`: הפעלה ב-EMR (ההרצה המקומית כבר מחוברת)
- [ ] **ב6** `analyze.py` ו-`docs/analysis.md`
- [ ] **ב7** הרצת Job 2 ב-AWS על הפלט של שותף א
- [ ] **ב8** Design ו-Communication של Job 2, ו-Results

במספרי ה-`TODO` שבקוד, A הוא א ו-B הוא ב. למשל, `TODO A2` הוא א2.

## איך החלקים מתחברים

Job 1 כותב קובץ מאפיינים, ו-Job 2 קורא אותו. הפורמט מוגדר ב-`common/FeatureRecord.java`:

</div>

```
word1 TAB word2 TAB path TAB count
dog   anim   X ^pobj as ^prep Y   112
```

<div dir="rtl">

שותף ב לא צריך לחכות ל-Job 1: הוא עובד על `samples/features-sample.txt`.

## הרצה

צריך Java 8 ומעלה, Maven ו-Hadoop (או EMR).

</div>

```bash
mvn package

# Partner A
hadoop jar target/hypernym-detection.jar job1 samples/biarcs-mini.txt output/features 2

# Partner B
hadoop jar target/hypernym-detection.jar job2 samples/features-sample.txt samples/hypernym-mini.txt output/vectors

# Everything
hadoop jar target/hypernym-detection.jar all samples/biarcs-mini.txt samples/hypernym-mini.txt output/all 1
```

<div dir="rtl">

תיקיית הפלט חייבת להיות חדשה בכל הרצה. עד שמשלימים את הקוד, ההרצה נעצרת עם הודעת `TODO`.

## עבודה ב-Git

כל אחד עובד ב-branch משלו: `part-a` או `part-b`. ממזגים ל-`main` כשהחלק עובד על קבצי הדוגמה. לא מעלים מפתחות AWS או קבצי Biarcs.

</div>
