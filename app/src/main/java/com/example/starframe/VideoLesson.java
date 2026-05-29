package com.example.starframe;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class VideoLesson implements Parcelable {
    private int id;
    private String title;
    private String videoId; // Default/English
    private String tamilVideoId;
    private String description;
    private String thumbnailUrl;
    private List<QuizQuestion> questions;

    public VideoLesson(int id, String title, String videoId, String tamilVideoId, String description, String thumbnailUrl, List<QuizQuestion> questions) {
        this.id = id;
        this.title = title;
        this.videoId = videoId;
        this.tamilVideoId = tamilVideoId;
        this.description = description;
        this.thumbnailUrl = thumbnailUrl;
        this.questions = questions;
    }

    protected VideoLesson(Parcel in) {
        id = in.readInt();
        title = in.readString();
        videoId = in.readString();
        tamilVideoId = in.readString();
        description = in.readString();
        thumbnailUrl = in.readString();
        questions = in.createTypedArrayList(QuizQuestion.CREATOR);
    }

    public static final Creator<VideoLesson> CREATOR = new Creator<VideoLesson>() {
        @Override
        public VideoLesson createFromParcel(Parcel in) {
            return new VideoLesson(in);
        }

        @Override
        public VideoLesson[] newArray(int size) {
            return new VideoLesson[size];
        }
    };

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getVideoId() { return videoId; }
    public String getTamilVideoId() { return tamilVideoId; }
    public String getDescription() { return description; }
    public String getThumbnailUrl() { return thumbnailUrl; }
    public List<QuizQuestion> getQuestions() { return questions; }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(title);
        dest.writeString(videoId);
        dest.writeString(tamilVideoId);
        dest.writeString(description);
        dest.writeString(thumbnailUrl);
        dest.writeTypedList(questions);
    }
}
