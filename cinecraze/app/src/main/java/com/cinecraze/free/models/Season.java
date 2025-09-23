package com.cinecraze.free.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Season implements Parcelable {

    @SerializedName("Season")
    private int seasonNumber;

    @SerializedName("SeasonPoster")
    private String seasonPoster;

    @SerializedName("Episodes")
    private List<Episode> episodes;

    protected Season(Parcel in) {
        seasonNumber = in.readInt();
        seasonPoster = in.readString();
        episodes = in.createTypedArrayList(Episode.CREATOR);
    }

    public static final Creator<Season> CREATOR = new Creator<Season>() {
        @Override
        public Season createFromParcel(Parcel in) {
            return new Season(in);
        }

        @Override
        public Season[] newArray(int size) {
            return new Season[size];
        }
    };

    // Getters
    public int getSeasonNumber() { return seasonNumber; }
    public String getSeasonPoster() { return seasonPoster; }
    public List<Episode> getEpisodes() { return episodes; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(seasonNumber);
        dest.writeString(seasonPoster);
        dest.writeTypedList(episodes);
    }
}
