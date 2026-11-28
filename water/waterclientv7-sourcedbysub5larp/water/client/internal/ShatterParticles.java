package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import water.client.module.FeatureModule;

public class ShatterParticles {
  private static final Random RANDOM = new Random();
  public final float amount;
  public final float primaryAmount;
  public final float secondaryAmount;
  public final float tertiaryAmount;
  public final float quaternaryAmount;
  public final float quinaryAmount;
  private final List<ShatterParticles.Fragment> fragments;

  public ShatterParticles(
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      float tertiaryAmount2,
      List<ShatterParticles.Velocity> list) {
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.tertiaryAmount = tertiaryAmount2;
    this.quaternaryAmount = amount2 + (secondaryAmount2 - amount2) / 2.0F;
    this.quinaryAmount = primaryAmount2 + (tertiaryAmount2 - primaryAmount2) / 2.0F;
    this.fragments =
        this.computeList(amount2, primaryAmount2, secondaryAmount2, tertiaryAmount2, list);
  }

  public ShatterParticles(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    this(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        computeList(floatValue, floatValue2, floatValue3, floatValue4, intValue));
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static ShatterParticles computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float rainGradient,
      float rainGradient2,
      float floatValue5,
      float floatValue6,
      int intValue,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      Random random) {
    float floatValue11 =
        (float)
            Math.sqrt(
                (floatValue5 - rainGradient)
                    * floatValue7
                    * (floatValue6 - rainGradient2)
                    / Math.max(1, intValue));
    ShatterParticles.Velocity.ensureInitialized();
    float floatValue12 = floatValue11 * floatValue10;
    List list =
        computeAmount(
            rainGradient,
            rainGradient2,
            floatValue5,
            floatValue6,
            intValue,
            floatValue7,
            floatValue12,
            random);
    List list2;
    if (floatValue8 > 0.001F
        && (list2 =
                    new ShatterParticles(floatValue, floatValue2, floatValue3, floatValue4, list)
                        .getFragments())
                .size()
            == list.size()) {
      for (int index = 0; index < list.size(); index++) {
        ShatterParticles.Velocity velocity2 = (ShatterParticles.Velocity) list.get(index);
        ShatterParticles.Velocity velocity3 =
            ((ShatterParticles.Fragment) list2.get(index)).velocity;
        float floatValue13 = velocity2.amount + (velocity3.amount - velocity2.amount) * floatValue8;
        velocity2.amount = max(floatValue13, rainGradient, floatValue5);
        floatValue13 =
            velocity2.primaryAmount
                + (velocity3.primaryAmount - velocity2.primaryAmount) * floatValue8;
        velocity2.primaryAmount = max(floatValue13, rainGradient2, floatValue6);
      }
    }
    if (floatValue9 > 0.001F) {
      float floatValue16 = floatValue11 * floatValue9 / floatValue7;
      for (int index2 = 0; index2 < list.size(); index2++) {
        ShatterParticles.Velocity velocity4 = (ShatterParticles.Velocity) list.get(index2);
        float floatValue17 = velocity4.amount + (random.nextFloat() * 2.0F - 1.0F) * floatValue16;
        float amount2 = max(floatValue17, rainGradient, floatValue5);
        float floatValue18 =
            velocity4.primaryAmount
                + (random.nextFloat() * 2.0F - 1.0F) * (floatValue11 * floatValue9);
        float floatValue19 = floatValue18;
        float primaryAmount2;
        floatValue18 = primaryAmount2 = max(floatValue19, rainGradient2, floatValue6);
        float floatValue20 = floatValue18;
        int intValue2 = index2;
        if (computeAmount(list, intValue2, amount2, floatValue20, floatValue7)
            >= floatValue12 * floatValue12) {
          velocity4.amount = amount2;
          velocity4.primaryAmount = primaryAmount2;
        }
      }
    }
    ShatterParticles shatterParticles2 =
        new ShatterParticles(floatValue, floatValue2, floatValue3, floatValue4, list);
    FeatureModule.ensureInitialized();
    return shatterParticles2;
  }

  public static ShatterParticles computeShatterParticles(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float rainGradient,
      float rainGradient2,
      float floatValue5,
      float floatValue6,
      int intValue,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10) {
    return computeAmount(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        rainGradient,
        rainGradient2,
        floatValue5,
        floatValue6,
        intValue,
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        RANDOM);
  }

  private static List computeList(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    ArrayList arrayList = new ArrayList(intValue);
    ShatterParticles.Velocity.ensureInitialized();
    for (int index = 0; index < intValue; index++) {
      arrayList.add(
          new ShatterParticles.Velocity(
              floatValue + RANDOM.nextFloat() * (floatValue3 - floatValue),
              floatValue2 + RANDOM.nextFloat() * (floatValue4 - floatValue2)));
    }
    return arrayList;
  }

  public List<ShatterParticles.Fragment> computeList(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      List<ShatterParticles.Velocity> list) {
    ArrayList arrayList = new ArrayList();
    ShatterParticles.Velocity.ensureInitialized();
    var list2 =
        Arrays.asList(
            new ShatterParticles.Velocity(floatValue, floatValue2),
            new ShatterParticles.Velocity(floatValue3, floatValue2),
            new ShatterParticles.Velocity(floatValue3, floatValue4),
            new ShatterParticles.Velocity(floatValue, floatValue4));
    int size = list.size();
    for (int index = 0; index < size; index++) {
      List list3 = new ArrayList(list2);
      for (int index2 = 0; index2 < size; index2++) {
        if (index2 != index) {
          float floatValue5 = 2.0F * (list.get(index2).amount - list.get(index).amount);
          float floatValue6 =
              2.0F * (list.get(index2).primaryAmount - list.get(index).primaryAmount);
          float floatValue7 =
              list.get(index).amount * list.get(index).amount
                  + list.get(index).primaryAmount * list.get(index).primaryAmount
                  - (list.get(index2).amount * list.get(index2).amount
                      + list.get(index2).primaryAmount * list.get(index2).primaryAmount);
          List list4 = list3;
          if ((list3 = this.matchesVelocity(list4, floatValue5, floatValue6, floatValue7))
              .isEmpty()) {
            break;
          }
        }
      }
      if (list3.size() >= 3) {
        arrayList.add(new ShatterParticles.Fragment(this, new ArrayList<>(list3)));
      }
    }
    return arrayList;
  }

  private List matchesVelocity(List list, float floatValue, float floatValue2, float floatValue3) {
    ArrayList arrayList = new ArrayList();
    int size = list.size();
    ShatterParticles.Velocity.ensureInitialized();
    for (int index = 0; index < size; index++) {
      ShatterParticles.Velocity velocity2 = (ShatterParticles.Velocity) list.get(index);
      ShatterParticles.Velocity velocity3 =
          (ShatterParticles.Velocity) list.get((index + 1) % size);
      ShatterParticles shatterParticles2 = this;
      ShatterParticles.Velocity velocity4 = velocity2;
      boolean flag = this.matchesVelocity(velocity2, floatValue, floatValue2, floatValue3);
      shatterParticles2 = this;
      velocity4 = velocity3;
      boolean flag2 = this.matchesVelocity(velocity3, floatValue, floatValue2, floatValue3);
      if (flag) {
        if (!flag2) {
          shatterParticles2 = this;
          velocity4 = velocity2;
          ShatterParticles.Velocity velocity8 =
              this.computeVelocity(velocity2, velocity3, floatValue, floatValue2, floatValue3);
          if (velocity8 != null) {
            arrayList.add(velocity8);
          }
        } else {
          arrayList.add(velocity3);
        }
      } else if (flag2) {
        shatterParticles2 = this;
        velocity4 = velocity2;
        ShatterParticles.Velocity velocity10 =
            this.computeVelocity(velocity2, velocity3, floatValue, floatValue2, floatValue3);
        if (velocity10 != null) {
          arrayList.add(velocity10);
        }
        arrayList.add(velocity3);
      }
    }
    return arrayList;
  }

  private ShatterParticles.Velocity computeVelocity(
      ShatterParticles.Velocity velocity2,
      ShatterParticles.Velocity velocity3,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    float floatValue4 = velocity3.amount - velocity2.amount;
    ShatterParticles.Velocity.ensureInitialized();
    float floatValue5 = velocity3.primaryAmount - velocity2.primaryAmount;
    if (Math.abs((floatValue * floatValue4 + floatValue2 * floatValue5)) < 1.0E-4) {
      return null;
    }
    float floatValue6 =
        -(floatValue * velocity2.amount + floatValue2 * velocity2.primaryAmount + floatValue3);
    float floatValue7 = floatValue6 / (floatValue * floatValue4 + floatValue2 * floatValue5);
    return floatValue7 >= 0.0F && floatValue7 <= 1.0F
        ? new ShatterParticles.Velocity(
            velocity2.amount + floatValue7 * floatValue4,
            velocity2.primaryAmount + floatValue7 * floatValue5)
        : null;
  }

  private static float computeAmount(
      List list, int intValue, float floatValue, float floatValue2, float floatValue3) {
    float MAX_VALUE = Float.MAX_VALUE;
    ShatterParticles.Velocity.ensureInitialized();
    for (int index = 0; index < list.size(); index++) {
      if (index != intValue) {
        ShatterParticles.Velocity velocity2 = (ShatterParticles.Velocity) list.get(index);
        float floatValue4 = (floatValue - velocity2.amount) * floatValue3;
        float floatValue5 = floatValue2 - velocity2.primaryAmount;
        MAX_VALUE = Math.min(MAX_VALUE, floatValue4 * floatValue4 + floatValue5 * floatValue5);
      }
    }
    return MAX_VALUE;
  }

  private static List computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      float floatValue5,
      float floatValue6,
      Random random) {
    ArrayList arrayList = new ArrayList(intValue);
    ShatterParticles.Velocity.ensureInitialized();
    for (int index = 0; index < intValue; index++) {
      ShatterParticles.Velocity velocity2 = null;
      float floatValue7 = -1.0F;
      for (int index2 = 0; index2 < 24; index2++) {
        ShatterParticles.Velocity velocity3 =
            new ShatterParticles.Velocity(
                floatValue + random.nextFloat() * (floatValue3 - floatValue),
                floatValue2 + random.nextFloat() * (floatValue4 - floatValue2));
        if (arrayList.isEmpty()) {
          velocity2 = velocity3;
          floatValue7 = Float.MAX_VALUE;
          break;
        }
        float primaryAmount2 = velocity3.primaryAmount;
        float amount2 = velocity3.amount;
        List list = arrayList;
        float floatValue8 = computeAmount(list, -1, amount2, primaryAmount2, floatValue5);
        if (floatValue8 > floatValue7) {
          floatValue7 = floatValue8;
          velocity2 = velocity3;
        }
        if (floatValue7 >= (floatValue6 * floatValue6)) {
          break;
        }
      }
      if (velocity2 != null && floatValue7 >= (floatValue6 * floatValue6)) {
        arrayList.add(velocity2);
      }
    }
    return arrayList;
  }

  private static float computeAmount(float floatValue) {
    ShatterParticles.Velocity.ensureInitialized();
    float floatValue2 = floatValue % 360.0F;
    if (floatValue2 >= 180.0F) {
      floatValue2 -= 360.0F;
    }
    if (floatValue2 < -180.0F) {
      floatValue2 += 360.0F;
    }
    return floatValue2;
  }

  private boolean matchesVelocity(
      ShatterParticles.Velocity velocity2, float floatValue, float floatValue2, float floatValue3) {
    ShatterParticles.Velocity.ensureInitialized();
    return floatValue * velocity2.amount + floatValue2 * velocity2.primaryAmount + floatValue3
        <= 0.0F;
  }

  public List<ShatterParticles.Fragment> getFragments() {
    return this.fragments;
  }

  public static class Fragment {
    public final ShatterParticles.Velocity velocity;
    public final ArrayList<ShatterParticles.Velocity> velocitys;
    final ShatterParticles shatterParticles;

    public Fragment(
        ShatterParticles shatterParticles2, ArrayList<ShatterParticles.Velocity> velocitys2) {
      this.shatterParticles = shatterParticles2;
      this.velocitys = velocitys2;
      this.velocity = this.getVelocity();
    }

    public ShatterParticles.Fragment getFragment() {
      ArrayList arrayList = new ArrayList(this.velocitys.size());
      ShatterParticles.Velocity.ensureInitialized();
      for (ShatterParticles.Velocity velocity2 : this.velocitys) {
        arrayList.add(new ShatterParticles.Velocity(velocity2.amount, velocity2.primaryAmount));
      }
      return new ShatterParticles.Fragment(this.shatterParticles, arrayList);
    }

    public ShatterParticles.Fragment computeFragment(
        float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = this.velocity.amount - floatValue;
      ShatterParticles.Velocity.ensureInitialized();
      float floatValue5 = this.velocity.primaryAmount - floatValue2;
      return this.computeFragment(
          ShatterParticles.computeAmount(
              (floatValue4 * floatValue3 * (floatValue5 < 0.0F ? 1 : -1))));
    }

    public ShatterParticles.Fragment computeFragment(float floatValue) {
      ShatterParticles.Velocity.ensureInitialized();
      if (floatValue == 0.0F) {
        return this;
      }
      for (ShatterParticles.Velocity velocity2 : this.velocitys) {
        float floatValue2 = velocity2.amount - this.velocity.amount;
        float floatValue3 = velocity2.primaryAmount - this.velocity.primaryAmount;
        float floatValue4 =
            (float)
                Math.toRadians(
                    Math.toDegrees(Math.atan2(floatValue3, floatValue2)) + floatValue - 90.0);
        float floatValue5 =
            (float) Math.sqrt(floatValue2 * floatValue2 + floatValue3 * floatValue3);
        velocity2.amount = this.velocity.amount - (float) Math.sin(floatValue4) * floatValue5;
        velocity2.primaryAmount =
            this.velocity.primaryAmount + (float) Math.cos(floatValue4) * floatValue5;
      }
      return this;
    }

    public ShatterParticles.Fragment computeFragment(float floatValue, float floatValue2) {
      float floatValue3 = floatValue - this.velocity.amount;
      ShatterParticles.Velocity.ensureInitialized();
      float floatValue4 = floatValue2 - this.velocity.primaryAmount;
      return floatValue3 == 0.0F && floatValue4 == 0.0F
          ? this
          : this.computeFragmentForFragment(floatValue3, floatValue4);
    }

    public ShatterParticles.Fragment computeFragmentForVelocitys(
        float floatValue, float floatValue2) {
      ShatterParticles.Velocity.ensureInitialized();
      if (floatValue == 0.0F) {
        return this;
      }
      float floatValue3 = 0.0F;
      for (ShatterParticles.Velocity velocity2 : this.velocitys) {
        float floatValue4 = (velocity2.amount - this.velocity.amount) * floatValue2;
        float floatValue5 = velocity2.primaryAmount - this.velocity.primaryAmount;
        floatValue3 =
            Math.max(
                floatValue3,
                (float) Math.sqrt(floatValue4 * floatValue4 + floatValue5 * floatValue5));
      }
      if (floatValue3 <= 1.0E-6F) {
        return this;
      }
      for (ShatterParticles.Velocity velocity3 : this.velocitys) {
        float floatValue6 = (velocity3.amount - this.velocity.amount) * floatValue2;
        float floatValue7 = velocity3.primaryAmount - this.velocity.primaryAmount;
        float floatValue8 =
            (float) Math.sqrt(floatValue6 * floatValue6 + floatValue7 * floatValue7);
        float floatValue9 = (float) Math.toRadians(floatValue * (floatValue8 / floatValue3));
        float floatValue10 = (float) Math.sin(floatValue9);
        float floatValue11 = (float) Math.cos(floatValue9);
        velocity3.amount =
            this.velocity.amount
                + (floatValue6 * floatValue11 - floatValue7 * floatValue10) / floatValue2;
        velocity3.primaryAmount =
            this.velocity.primaryAmount + (floatValue6 * floatValue10 + floatValue7 * floatValue11);
      }
      return this;
    }

    public float computeAmount(float floatValue, float floatValue2) {
      float floatValue3 = this.velocity.amount - floatValue;
      float floatValue4 = this.velocity.primaryAmount - floatValue2;
      return (float) Math.sqrt(floatValue3 * floatValue3 + floatValue4 * floatValue4);
    }

    public ShatterParticles.Fragment computeFragmentWithAmountAmountAmount(
        float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = this.velocity.amount - floatValue;
      float floatValue5 = this.velocity.primaryAmount - floatValue2;
      float floatValue6 = (float) (Math.atan2(floatValue5, floatValue4) + Math.toRadians(90.0));
      return this.computeFragmentForFragment(
          -((float) Math.sin(floatValue6)) * floatValue3,
          (float) Math.cos(floatValue6) * floatValue3);
    }

    public ShatterParticles.Fragment computeFragmentAndComputeFragmentWithAmountAmountAmount(
        float floatValue, float floatValue2, float floatValue3) {
      return this.computeFragmentWithAmountAmountAmount(floatValue, floatValue2, -floatValue3);
    }

    public ShatterParticles.Fragment computeFragmentAndComputeAmount(
        float floatValue, float floatValue2, float floatValue3) {
      float floatValue4 = this.velocity.amount - floatValue;
      ShatterParticles.Velocity.ensureInitialized();
      float floatValue5 = this.velocity.primaryAmount - floatValue2;
      return this.computeFragment(
          ShatterParticles.computeAmount(
              (floatValue5 * floatValue3 * (floatValue4 > 0.0F ? 1 : -1))));
    }

    public ShatterParticles.Fragment computeFragmentWithAmountAmount(
        float floatValue, float floatValue2) {
      ShatterParticles.Velocity.ensureInitialized();
      if (floatValue == 0.0F) {
        return this;
      }
      float floatValue3 = (float) Math.toRadians(floatValue);
      float floatValue4 = (float) Math.sin(floatValue3);
      float floatValue5 = (float) Math.cos(floatValue3);
      for (ShatterParticles.Velocity velocity2 : this.velocitys) {
        float floatValue6 = (velocity2.amount - this.velocity.amount) * floatValue2;
        float floatValue7 = velocity2.primaryAmount - this.velocity.primaryAmount;
        velocity2.amount =
            this.velocity.amount
                + (floatValue6 * floatValue5 - floatValue7 * floatValue4) / floatValue2;
        velocity2.primaryAmount =
            this.velocity.primaryAmount + (floatValue6 * floatValue4 + floatValue7 * floatValue5);
      }
      return this;
    }

    public ShatterParticles.Fragment computeFragmentForFragment(
        float floatValue, float floatValue2) {
      this.velocity.amount += floatValue;
      ShatterParticles.Velocity.ensureInitialized();
      this.velocity.primaryAmount += floatValue2;
      for (ShatterParticles.Velocity velocity2 : this.velocitys) {
        velocity2.amount += floatValue;
        velocity2.primaryAmount += floatValue2;
      }
      return this;
    }

    public ShatterParticles.Velocity getVelocity() {
      ShatterParticles.Velocity velocity2 = new ShatterParticles.Velocity(0.0F, 0.0F);
      ShatterParticles.Velocity.ensureInitialized();
      for (ShatterParticles.Velocity velocity3 : this.velocitys) {
        velocity2.amount = velocity2.amount + velocity3.amount;
        velocity2.primaryAmount = velocity2.primaryAmount + velocity3.primaryAmount;
      }
      int intValue = Math.max(1, this.velocitys.size());
      velocity2.amount /= intValue;
      velocity2.primaryAmount /= intValue;
      return velocity2;
    }

    public List<ShatterParticles.Velocity> getVelocitys() {
      return this.velocitys;
    }
  }

  public static class Velocity {
    public float amount;
    public float primaryAmount;

    public Velocity(float amount2, float primaryAmount2) {
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
    }

    public float computeAmount(float floatValue, float floatValue2) {
      return (this.amount - floatValue) / (floatValue2 - floatValue);
    }

    public float computeAmountWithAmountAmount(float floatValue, float floatValue2) {
      return 1.0F - (floatValue2 - this.primaryAmount) / (floatValue2 - floatValue);
    }

    public static void ensureInitialized() {}
  }
}
