package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		int[] array = { 5, 8, 3, 1 };

		int[] sortedArray = mergeSort(array);

		System.out.println(Arrays.toString(sortedArray));
	}

	public static int[] mergeSort(int[] liste) {

		if (liste.length <= 1) {
			return liste;
		}

		int mitte = liste.length / 2;

		int[] linkeListe = Arrays.copyOfRange(liste, 0, mitte);
		int[] rechteListe = Arrays.copyOfRange(liste, mitte, liste.length);

		linkeListe = mergeSort(linkeListe);
		rechteListe = mergeSort(rechteListe);
		return merge(linkeListe, rechteListe);
	}

	private static int[] merge(int[] links, int[] rechts) {

		int[] ergebnis = new int[links.length + rechts.length];

		int i = 0;
		int j = 0;
		int k = 0;
		while (i < links.length && j < rechts.length) {
			if (links[i] <= rechts[j]) {
				ergebnis[k++] = links[i++];
			} else {
				ergebnis[k++] = rechts[j++];
			}
		}

		while (i < links.length) {
			ergebnis[k++] = links[i++];
		}
		while (j < rechts.length) {
			ergebnis[k++] = rechts[j++];
		}

		return ergebnis;
	}
}
