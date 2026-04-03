import csv
import os
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt

OUTPUT_DIR = "output"
IMAGES_DIR = "output/images"

FUNCTIONS = [
    "sin",
    "ln",
    "cos",
    "cot",
    "csc",
    "sec",
    "log2",
    "log3",
    "log5",
    "log10",
    "trig_expression",
    "log_expression",
    "function_system",
]


def read_csv(filepath):
    xs, ys = [], []
    with open(filepath, newline="") as f:
        reader = csv.reader(f)
        header = next(reader)  # skip header
        for row in reader:
            xs.append(float(row[0]))
            ys.append(float(row[1]))
    return xs, ys


def plot_function(name, xs, ys, dest):
    fig, ax = plt.subplots(figsize=(10, 6))
    ax.plot(xs, ys, marker=".", markersize=3, linewidth=1, label=name)
    ax.set_title(f"{name}(x)")
    ax.set_xlabel("x")
    ax.set_ylabel("y")
    ax.axhline(0, color="gray", linewidth=0.5)
    ax.axvline(0, color="gray", linewidth=0.5)
    ax.legend()
    ax.grid(True, alpha=0.3)
    fig.tight_layout()
    fig.savefig(dest, dpi=150)
    plt.close(fig)


def main():
    os.makedirs(IMAGES_DIR, exist_ok=True)

    for name in FUNCTIONS:
        csv_path = os.path.join(OUTPUT_DIR, f"{name}.csv")
        if not os.path.exists(csv_path):
            print(f"SKIP (not found): {csv_path}")
            continue

        xs, ys = read_csv(csv_path)
        img_path = os.path.join(IMAGES_DIR, f"{name}.png")
        plot_function(name, xs, ys, img_path)
        print(f"Saved: {img_path}")


if __name__ == "__main__":
    main()
