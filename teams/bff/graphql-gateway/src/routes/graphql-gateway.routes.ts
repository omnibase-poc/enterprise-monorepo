import { Router } from 'express';
import { Ugraphql-gatewayController } from '../controllers/graphql-gateway.controller';

const router = Router();
const controller = new Ugraphql-gatewayController();

router.get('/', controller.getAll);
router.get('/:id', controller.getById);
router.post('/', controller.create);
router.put('/:id', controller.update);
router.delete('/:id', controller.delete);

export default router;
