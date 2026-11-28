package water.client.internal;

public final class MiningRegion {
  private final int count;
  private final int primaryCount;
  private final int secondaryCount;
  private final int tertiaryCount;
  private final int quaternaryCount;
  private final int quinaryCount;
  private final int senaryCount;
  private final boolean enabled;
  private final boolean primaryEnabled;
  private final boolean secondaryEnabled;
  private final boolean tertiaryEnabled;

  public MiningRegion(
      int count2,
      int primaryCount2,
      int secondaryCount2,
      int tertiaryCount2,
      int quaternaryCount2,
      int quinaryCount2,
      boolean enabled2,
      boolean primaryEnabled2,
      boolean secondaryEnabled2,
      boolean tertiaryEnabled2,
      int senaryCount2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.tertiaryCount = tertiaryCount2;
    this.quaternaryCount = quaternaryCount2;
    this.quinaryCount = quinaryCount2;
    this.enabled = enabled2;
    this.primaryEnabled = primaryEnabled2;
    this.secondaryEnabled = secondaryEnabled2;
    this.tertiaryEnabled = tertiaryEnabled2;
    this.senaryCount = senaryCount2;
  }

  public static int computeCount(int intValue) {
    return intValue + 1;
  }

  public static boolean matchesCount(int intValue, int intValue2, int intValue3) {
    int intValue4 = intValue3 - 1;
    return intValue2 == intValue4
        || intValue > intValue4 && intValue2 < intValue && intValue2 > intValue4;
  }

  public int max() {
    int intValue;
    label22:
    {
      label21:
      {
        if (this.enabled) {
          if (this.primaryEnabled) {
            break label21;
          }
        } else {
          if (!this.secondaryEnabled) {
            break label21;
          }
        }
        intValue = this.tertiaryCount;
        break label22;
      }
      intValue = this.count;
    }
    int intValue2 = intValue;
    intValue = this.count;
    int tertiaryCount2 = this.tertiaryCount;
    int intValue3;
    if (intValue2 == this.count) {
      intValue3 = this.count + Math.min(1, (this.tertiaryCount - this.count) / 2);
    } else {
      intValue3 = this.tertiaryCount - Math.min(1, (this.tertiaryCount - this.count) / 2);
    }
    return Math.max(intValue, Math.min(tertiaryCount2, intValue3));
  }

  public int maxAndMin() {
    int intValue;
    label22:
    {
      label21:
      {
        if (this.enabled) {
          if (!this.secondaryEnabled) {
            break label21;
          }
        } else {
          if (this.primaryEnabled) {
            break label21;
          }
        }
        intValue = this.quinaryCount;
        break label22;
      }
      intValue = this.secondaryCount;
    }
    int intValue2 = intValue;
    intValue = this.secondaryCount;
    int quinaryCount2 = this.quinaryCount;
    int intValue3;
    if (intValue2 == this.secondaryCount) {
      intValue3 = this.secondaryCount + Math.min(1, (this.quinaryCount - this.secondaryCount) / 2);
    } else {
      intValue3 = this.quinaryCount - Math.min(1, (this.quinaryCount - this.secondaryCount) / 2);
    }
    return Math.max(intValue, Math.min(quinaryCount2, intValue3));
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public int computeCountWithCount(int intValue) {
    int intValue2;
    if (this.tertiaryEnabled) {
      intValue2 = this.quaternaryCount - intValue;
    } else {
      intValue2 = intValue - this.primaryCount;
    }
    return intValue2 / this.senaryCount;
  }

  public int secondaryComputeCount(int intValue, int intValue2) {
    int intValue3 = this.enabled ? intValue2 : intValue;
    int intValue4;
    if (this.secondaryEnabled) {
      if (this.enabled) {
        intValue4 = this.quinaryCount;
      } else {
        intValue4 = this.tertiaryCount;
      }
      intValue4 -= intValue3;
    } else {
      int intValue5;
      if (this.enabled) {
        intValue5 = this.secondaryCount;
      } else {
        intValue5 = this.count;
      }
      intValue4 = intValue3 - intValue5;
    }
    return intValue4 / this.senaryCount;
  }

  public int computeCount(int intValue, int intValue2) {
    boolean flag = this.primaryEnabled ^ (this.secondaryComputeCount(intValue, intValue2) & 1) != 0;
    int intValue3 = this.enabled ? intValue : intValue2;
    int intValue4;
    if (flag) {
      int intValue5;
      if (this.enabled) {
        intValue5 = this.count;
      } else {
        intValue5 = this.secondaryCount;
      }
      intValue4 = intValue3 - intValue5;
    } else {
      if (this.enabled) {
        intValue4 = this.tertiaryCount;
      } else {
        intValue4 = this.quinaryCount;
      }
      intValue4 -= intValue3;
    }
    return intValue4;
  }

  private int floorDiv(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = this.secondaryCount;
    } else {
      intValue3 = this.count;
    }
    int intValue4 = intValue3;
    if (this.enabled) {
      intValue3 = this.quinaryCount;
    } else {
      intValue3 = this.tertiaryCount;
    }
    int intValue5 = intValue3;
    if (this.secondaryEnabled) {
      int intValue6 = this.secondaryComputeCount(intValue, intValue2);
      intValue3 = intValue5 - intValue6 * this.senaryCount;
    } else {
      int intValue7 = this.secondaryComputeCount(intValue, intValue2);
      intValue3 = intValue4 + intValue7 * this.senaryCount;
    }
    int intValue8 = intValue3;
    if (this.secondaryEnabled) {
      intValue3 = Math.max(intValue4, intValue8 - this.senaryCount + 1);
    } else {
      intValue3 = Math.min(intValue5, intValue8 + this.senaryCount - 1);
    }
    return Math.floorDiv(intValue8 + intValue3, 2);
  }

  public int max(int intValue) {
    int intValue2;
    if (this.tertiaryEnabled) {
      intValue2 = this.primaryCount;
      int quaternaryCount2 = this.quaternaryCount;
      int countWithCount = this.computeCountWithCount(intValue);
      quaternaryCount2 -= countWithCount * this.senaryCount;
      intValue2 = Math.max(intValue2, quaternaryCount2 - this.senaryCount + 1);
    } else {
      intValue2 = this.primaryCount;
      int countWithCount2 = this.computeCountWithCount(intValue);
      intValue2 += countWithCount2 * this.senaryCount;
    }
    return intValue2;
  }

  public int floorDiv(int intValue) {
    int intValue2;
    if (this.tertiaryEnabled) {
      intValue2 = this.quaternaryCount;
      int countWithCount = this.computeCountWithCount(intValue);
      intValue2 -= countWithCount * this.senaryCount;
    } else {
      intValue2 = this.primaryCount;
      int countWithCount2 = this.computeCountWithCount(intValue);
      intValue2 += countWithCount2 * this.senaryCount;
    }
    int intValue3 = intValue2;
    if (this.tertiaryEnabled) {
      intValue2 = Math.max(this.primaryCount, intValue3 - this.senaryCount + 1);
    } else {
      intValue2 = Math.min(this.quaternaryCount, intValue3 + this.senaryCount - 1);
    }
    return Math.floorDiv(intValue3 + intValue2, 2);
  }

  public int computeCount(int intValue, int intValue2, int intValue3) {
    int intValue4;
    if (this.tertiaryEnabled) {
      intValue4 = this.quaternaryCount;
      int countWithCount = this.computeCountWithCount(intValue2);
      intValue4 -= countWithCount * this.senaryCount;
    } else {
      intValue4 = this.primaryCount;
      int countWithCount2 = this.computeCountWithCount(intValue2);
      intValue4 += countWithCount2 * this.senaryCount;
    }
    int intValue5 = intValue4;
    if (this.tertiaryEnabled) {
      intValue4 = Math.max(this.primaryCount, intValue5 - this.senaryCount + 1);
    } else {
      intValue4 = Math.min(this.quaternaryCount, intValue5 + this.senaryCount - 1);
    }
    intValue4 = Math.abs(intValue2 - Math.floorDiv(intValue5 + intValue4, 2));
    int intValue7 = this.enabled ? intValue3 : intValue;
    return intValue4 + Math.abs(intValue7 - this.floorDiv(intValue, intValue3));
  }

  public boolean canComputeCount(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    return this.computeCountWithCount(intValue2) == this.computeCountWithCount(intValue5)
        && this.secondaryComputeCount(intValue, intValue3)
            == this.secondaryComputeCount(intValue4, intValue6)
        && this.computeCount(intValue, intValue3) == this.computeCount(intValue4, intValue6);
  }

  public boolean canComputeCount(int intValue, int intValue2, int intValue3) {
    if (this.senaryCount == 3 && this.computeCount(intValue, intValue2, intValue3) == 0) {
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          int intValue4 = intValue + (this.enabled ? 0 : index);
          int intValue5 = intValue2 + index2;
          int intValue6 = intValue3 + (this.enabled ? index : 0);
          if (intValue4 < this.count) {
            return false;
          }
          if (intValue4 > this.tertiaryCount) {
            return false;
          }
          if (intValue5 < this.primaryCount) {
            return false;
          }
          if (intValue5 > this.quaternaryCount) {
            return false;
          }
          if (intValue6 < this.secondaryCount) {
            return false;
          }
          if (intValue6 > this.quinaryCount
              || !this.canComputeCount(
                  intValue, intValue2, intValue3, intValue4, intValue5, intValue6)) {
            return false;
          }
        }
      }
      return true;
    } else {
      return false;
    }
  }

  public int tertiaryComputeCount(int intValue, int intValue2) {
    int intValue3 = this.secondaryEnabled ? -1 : 1;
    return intValue3 * (this.enabled ? intValue2 : intValue);
  }

  private int computeCountWithCountCount(int intValue, int intValue2) {
    boolean flag = this.primaryEnabled ^ (this.secondaryComputeCount(intValue, intValue2) & 1) != 0;
    int intValue3;
    if (flag) {
      if (this.enabled) {
        intValue3 = this.count;
      } else {
        intValue3 = this.secondaryCount;
      }
      intValue3 += 1;
    } else {
      if (this.enabled) {
        intValue3 = this.tertiaryCount;
      } else {
        intValue3 = this.quinaryCount;
      }
      intValue3 -= 1;
    }
    return intValue3;
  }

  public int computeCountAndComputeCountWithCountCount(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = this.computeCountWithCountCount(intValue, intValue2);
    } else {
      intValue3 = intValue;
    }
    return intValue3;
  }

  public int computeCountForMiningRegion(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = intValue2;
    } else {
      intValue3 = this.computeCountWithCountCount(intValue, intValue2);
    }
    return intValue3;
  }

  public boolean canComputeCountWithCountCountCount(int intValue, int intValue2, int intValue3) {
    if (this.senaryCount == 3
        && this.secondaryComputeCount(intValue, intValue3) != 0
        && intValue2 == this.floorDiv(intValue2)) {
      int intValue4 = this.enabled ? intValue : intValue3;
      if (intValue4 == this.computeCountWithCountCount(intValue, intValue3)) {
        for (int index = -1; index <= 1; index++) {
          for (int index2 = -1; index2 <= 1; index2++) {
            int intValue5 = intValue + (this.enabled ? index : 0);
            int intValue6 = intValue2 + index2;
            int intValue7 = intValue3 + (this.enabled ? 0 : index);
            if (intValue5 < this.count) {
              return false;
            }
            if (intValue5 > this.tertiaryCount) {
              return false;
            }
            if (intValue6 < this.primaryCount) {
              return false;
            }
            if (intValue6 > this.quaternaryCount) {
              return false;
            }
            if (intValue7 < this.secondaryCount) {
              return false;
            }
            if (intValue7 > this.quinaryCount
                || this.computeCountWithCount(intValue6) != this.computeCountWithCount(intValue2)
                || this.secondaryComputeCount(intValue5, intValue7)
                    != this.secondaryComputeCount(intValue, intValue3)
                || this.computeCount(intValue5, intValue7) >= 3) {
              return false;
            }
          }
        }
        return true;
      }
    }
    return false;
  }

  public int computeCountForMiningRegion(int intValue) {
    int intValue2;
    if (this.enabled) {
      intValue2 = intValue;
    } else {
      intValue2 = intValue + (this.secondaryEnabled ? 2 : -2);
    }
    return intValue2;
  }

  public int primaryComputeCount(int intValue) {
    int intValue2;
    if (this.enabled) {
      intValue2 = intValue + (this.secondaryEnabled ? 2 : -2);
    } else {
      intValue2 = intValue;
    }
    return intValue2;
  }

  private int primaryComputeCount(int intValue, int intValue2) {
    return this.primaryEnabled ^ (this.secondaryComputeCount(intValue, intValue2) & 1) != 0
        ? -2
        : 2;
  }

  public int floorDivWithCountCount(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = intValue + this.primaryComputeCount(intValue, intValue2);
    } else {
      intValue3 = this.floorDiv(intValue, intValue2);
    }
    return intValue3;
  }

  public int floorDivAndComputeCount(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = this.floorDiv(intValue, intValue2);
    } else {
      intValue3 = intValue2 + this.primaryComputeCount(intValue, intValue2);
    }
    return intValue3;
  }

  public int computeCountAndFloorDiv(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = intValue;
    } else {
      intValue3 = this.floorDiv(intValue, intValue2);
    }
    return intValue3;
  }

  public int quaternaryComputeCount(int intValue, int intValue2) {
    int intValue3;
    if (this.enabled) {
      intValue3 = this.floorDiv(intValue, intValue2);
    } else {
      intValue3 = intValue2;
    }
    return intValue3;
  }
}
