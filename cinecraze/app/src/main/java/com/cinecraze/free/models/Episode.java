package com.cinecraze.free.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Episode implements Parcelable {

    @SerializedName("id")
    private int id;

    @SerializedName("type")
    private String type;

    @SerializedName("Episode")
    private int episodeNumber;

    @SerializedName("Title")
    private String title;

    @SerializedName("Description")
    private String description;

    @SerializedName("Thumbnail")
    private String thumbnail;

    @SerializedName("Duration")
    private String duration;

    @SerializedName("Servers")
    private List<Server> servers;

    protected Episode(Parcel in) {
        id = in.readInt();
        type = in.readString();
        episodeNumber = in.readInt();
        title = in.readString();
        description = in.readString();
        thumbnail = in.readString();
        duration = in.readString();
        servers = in.createTypedArrayList(Server.CREATOR);
    }

    public static final Creator<Episode> CREATOR = new Creator<Episode>() {
        @Override
        public Episode createFromParcel(Parcel in) {
            return new Episode(in);
        }

        @Override
        public Episode[] newArray(int size) {
            return new Episode[size];
        }
    };

    // Getters
    public int getId() { return id; }
    public String getType() { return type; }
    public int getEpisodeNumber() { return episodeNumber; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getThumbnail() { return thumbnail; }
    public String getDuration() { return duration; }
    public List<Server> getServers() { return servers; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(type);
        dest.writeInt(episodeNumber);
        dest.writeString(title);
        dest.writeString(description);
        dest.writeString(thumbnail);
        dest.writeString(duration);
        dest.writeTypedList(servers);
    }
}
