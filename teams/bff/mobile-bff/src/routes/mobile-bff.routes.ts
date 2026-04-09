import { Router } from 'express';
import { Umobile-bffController } from '../controllers/mobile-bff.controller';

const router = Router();
const controller = new Umobile-bffController();

router.get('/', controller.getAll);
router.get('/:id', controller.getById);
router.post('/', controller.create);
router.put('/:id', controller.update);
router.delete('/:id', controller.delete);

export default router;
