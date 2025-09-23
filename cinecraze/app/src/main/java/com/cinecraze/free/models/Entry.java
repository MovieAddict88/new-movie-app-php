package com.cinecraze.free.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@Entity(tableName = "watchlist")
public class Entry implements Parcelable {

    @PrimaryKey
    @SerializedName("id")
    private int id;

    @SerializedName("type")
    private String type;

    @SerializedName("Title")
    private String title;

    @SerializedName("Description")
    private String description;

    @SerializedName("Poster")
    private String poster;

    @SerializedName("Thumbnail")
    private String thumbnail;

    @SerializedName("Rating")
    private float rating;

    @SerializedName("Year")
    private int year;

    @SerializedName("parentalRating")
    private String parentalRating;

    @SerializedName("Duration")
    private String duration;

    @Ignore
    @SerializedName("Servers")
    private List<Server> servers;

    @Ignore
    @SerializedName("Seasons")
    private List<Season> seasons;

    // Default constructor for Room
    public Entry() {}

    protected Entry(Parcel in) {
        id = in.readInt();
        type = in.readString();
        title = in.readString();
        description = in.readString();
        poster = in.readString();
        thumbnail = in.readString();
        rating = in.readFloat();
        year = in.readInt();
        parentalRating = in.readString();
        duration = in.readString();
        servers = in.createTypedArrayList(Server.CREATOR);
        seasons = in.createTypedArrayList(Season.CREATOR);
    }

    public static final Creator<Entry> CREATOR = new Creator<Entry>() {
        @Override
        public Entry createFromParcel(Parcel in) {
            return new Entry(in);
        }

        @Override
        public Entry[] newArray(int size) {
            return new Entry[size];
        }
    };

    // Getters and Setters for Room
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    public String getThumbnail() { return thumbnail; }
    public void setThumbnail(String thumbnail) { this.thumbnail = thumbnail; }
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getParentalRating() { return parentalRating; }
    public void setParentalRating(String parentalRating) { this.parentalRating = parentalRating; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public List<Server> getServers() { return servers; }
    public void setServers(List<Server> servers) { this.servers = servers; }
    public List<Season> getSeasons() { return seasons; }
    public void setSeasons(List<Season> seasons) { this.seasons = seasons; }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(type);
        dest.writeString(title);
        dest.writeString(description);
        dest.writeString(poster);
        dest.writeString(thumbnail);
        dest.writeFloat(rating);
        dest.writeInt(year);
        dest.writeString(parentalRating);
        dest.writeString(duration);
        dest.writeTypedList(servers);
        dest.writeTypedList(seasons);
    }
}
