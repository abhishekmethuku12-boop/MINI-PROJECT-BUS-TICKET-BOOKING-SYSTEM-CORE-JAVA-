package com.entities.mainflow;

public class Place {
	 int placeId;
	 String placeName;
	public Place( String placeName,int placeId) {
		super();
		this.placeId = placeId;
		this.placeName = placeName;
	}
	@Override
	public String toString() {
		return  " placeName=" + placeName ;
	}
	public int getPlaceId() {
		return placeId;
	}
	public String getPlaceName() {
		return placeName;
	}
	
	 
	
}
