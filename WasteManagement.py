import pandas as pd

# Load dataset

data=pd.read_csv("waste_data.csv")

print("Waste Dashboard")

for index,row in data.iterrows():


    if row["fill_level"]>=80:

        print(
        "Alert:",
        row["location"],
        "bin is full"
        )


average=data["fill_level"].mean()


print(
"Average Waste Level:",
average
)
