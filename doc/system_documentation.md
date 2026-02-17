# EmotiLog System Documentation

## UML
- Source: `doc/uml/EmotiLog.puml`


## Class Responsibilities (concise)
- `MainActivity`: Logging UI + daily pie chart.
- `EmotionLogsActivity`: Console-style logs for selected day.
- `SummaryActivity`: Per-emotion summary rows (count + percent).
- `EmotionDbHelper`: SQLite persistence and queries.
- `EmoticonCatalog`: Preset emoticon mappings.
- `DateState`: Shared selected-day state across activities.
- `Emoticon`: Immutable emoticon mapping.
- `EmotionEvent`: Immutable logged event.
- `SummaryRow`: Immutable summary row.
- `SummaryAdapter`: Binds summary rows to RecyclerView.

## Citations
- MPAndroidChart (Phil Jay) — Apache-2.0 — https://github.com/PhilJay/MPAndroidChart
  - Used for: Pie chart visualization.
