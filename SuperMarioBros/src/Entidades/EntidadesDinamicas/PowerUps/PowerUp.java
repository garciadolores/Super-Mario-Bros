package Entidades.EntidadesDinamicas.PowerUps;

import Entidades.EntidadesDinamicas.EntidadDinamica;
import Fabricas.Sprite;

public abstract class PowerUp extends EntidadDinamica {

	protected PowerUp(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}
}