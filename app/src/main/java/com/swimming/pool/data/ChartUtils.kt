package com.swimming.pool.data

import android.content.Context
import android.graphics.Color
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

object ChartUtils {
    fun setupPoolStatusChart(context: Context, chart: LineChart, chlorineLevels: List<Float>, phLevels: List<Float>, days: List<String>) {
        // Entries
        val chlorineEntries = chlorineLevels.mapIndexed { index, value ->
            Entry(index.toFloat(), value)
        }

        val phEntries = phLevels.mapIndexed { index, value ->
            Entry(index.toFloat(), value)
        }

        // Chlorine Dataset
        val chlorineDataSet = LineDataSet(chlorineEntries, "Chlorine (ppm)").apply {
            color = Color.parseColor("#007AFF")
            circleRadius = 4f
            setCircleColor(Color.parseColor("#007AFF"))
            valueTextSize = 10f
            lineWidth = 2f
        }

        // pH Dataset
        val phDataSet = LineDataSet(phEntries, "pH Level").apply {
            color = Color.parseColor("#FF9500")
            circleRadius = 4f
            setCircleColor(Color.parseColor("#FF9500"))
            valueTextSize = 10f
            lineWidth = 2f
        }

        // ✅ Move legend (labels) to top center
        val legend = chart.legend
        legend.isEnabled = true
        legend.verticalAlignment = Legend.LegendVerticalAlignment.TOP
        legend.horizontalAlignment = Legend.LegendHorizontalAlignment.LEFT
        legend.orientation = Legend.LegendOrientation.HORIZONTAL
        legend.setDrawInside(false)
        legend.textSize = 12f
        legend.textColor = Color.DKGRAY

        legend.yOffset = 12f // space between legend and chart
        chart.extraTopOffset = 10f // small top padding for breathing room

        // Set data
        val lineData = LineData(chlorineDataSet, phDataSet)
        chart.data = lineData

        // Chart customization
        chart.description.isEnabled = false
        chart.axisRight.isEnabled = false
        chart.setTouchEnabled(true)
        chart.setPinchZoom(true)

        // X-Axis setup
        val xAxis = chart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setDrawGridLines(false)
        xAxis.valueFormatter = IndexAxisValueFormatter(days)
        xAxis.granularity = 1f

        // Y-Axis setup
        chart.axisLeft.axisMinimum = 0f

        chart.animateX(1200)
        chart.invalidate()
    }
}