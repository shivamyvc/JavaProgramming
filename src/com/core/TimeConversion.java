package com.core;

public class TimeConversion {

	public static void main(String[] args) {
		System.out.println(getDuration(-1));
		System.out.println(getDuration(3234));
		System.out.println(getDuration(65, 34));

	}

	public static String getDuration(int seconds) {
		if (seconds >= 0) {
			int minutes = seconds / 60;
			return getDuration(minutes, seconds);

		} else
			return "Invalid Seconds Given";
	}

	public static String getDuration(int minutes, int seconds) {
		if (minutes >= 0) {
			if (seconds >= 0 ) {
				int hours = minutes / 60;
				int remainingMinutes = minutes % 60;
				int remianingSeconds = seconds % 60;
				return hours + "h:" + remainingMinutes + "m:" + remianingSeconds + "s";
			} else
				return "Invalid Seconds Given";

		} else {
			return "Invalid Minutes Given";
		}
	}
}
