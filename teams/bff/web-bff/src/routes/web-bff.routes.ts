import { Router } from 'express';
import { Uweb-bffController } from '../controllers/web-bff.controller';

const router = Router();
const controller = new Uweb-bffController();

router.get('/', controller.getAll);
router.get('/:id', controller.getById);
router.post('/', controller.create);
router.put('/:id', controller.update);
router.delete('/:id', controller.delete);

export default router;
