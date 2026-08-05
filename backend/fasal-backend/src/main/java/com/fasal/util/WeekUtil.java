package com.fasal.util;

import com.fasal.entity.WeatherDaily;

import java.util.ArrayList;
import java.util.List;

public class WeekUtil {
    private WeekUtil(){}

    public static List<List<WeatherDaily>> splitIntoWeeks(List<WeatherDaily> records) {

        List<List<WeatherDaily>> weeks = new ArrayList<>();
        int totalDays = records.size();
        int index = 0;

        if (totalDays == 365) {
            for (int week = 1; week <= 51; week++) {
                weeks.add(
                        new ArrayList<>(
                                records.subList(index, index + 7)
                        )
                );
                index += 7;
            }

            weeks.add(
                    new ArrayList<>(
                            records.subList(index, records.size())
                    )
            );

        } else if (totalDays == 366) {

            for (int week = 1; week <= 50; week++) {
                weeks.add(
                        new ArrayList<>(
                                records.subList(index, index + 7)
                        )
                );
                index += 7;
            }

            weeks.add(
                    new ArrayList<>(
                            records.subList(index, index + 8)
                    )
            );
            index += 8;

            weeks.add(
                    new ArrayList<>(
                            records.subList(index, records.size())
                    )
            );

        } else {
            for (int i = 0; i < records.size(); i += 7) {
                weeks.add(
                        new ArrayList<>(
                                records.subList(
                                        i,
                                        Math.min(i + 7, records.size())
                                )
                        )
                );
            }
        }
        return weeks;
    }
}
